package com.campusloop.service;

import com.campusloop.dto.*;
import com.campusloop.entity.*;
import com.campusloop.enums.*;
import com.campusloop.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PurchaseService {

    private final PurchaseRequestRepository requestRepository;
    private final ExchangeRepository exchangeRepository;
    private final ProductRepository productRepository;
    private final StudentRepository studentRepository;

    public PurchaseService(
            PurchaseRequestRepository requestRepository,
            ExchangeRepository exchangeRepository,
            ProductRepository productRepository,
            StudentRepository studentRepository) {

        this.requestRepository = requestRepository;
        this.exchangeRepository = exchangeRepository;
        this.productRepository = productRepository;
        this.studentRepository = studentRepository;
    }

    // 1. Send purchase request

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public PurchaseRequestResponse sendRequest(
            PurchaseRequestDTO dto, String email) {

        Student buyer = getActiveStudent(email);
        Product product = lockProduct(dto.productId());

        if (product.getSeller().getStudentId()
                .equals(buyer.getStudentId())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "You cannot purchase your own product"
            );
        }

        if (product.getStatus() != ProductStatus.AVAILABLE) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Product is not available"
            );
        }

        if (product.getSeller().getStatus()
                != AccountStatus.ACTIVE) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Seller account is not active"
            );
        }

        boolean alreadyRequested = requestRepository
            .existsByBuyerStudentIdAndProductProductIdAndStatus(
                buyer.getStudentId(),
                product.getProductId(),
                RequestStatus.PENDING
            );

        if (alreadyRequested) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "You already sent a request for this product"
            );
        }

        PurchaseRequest request = new PurchaseRequest();

        request.setBuyer(buyer);
        request.setProduct(product);
        request.setMessage(
            dto.message() == null ? "" : dto.message().trim()
        );
        request.setStatus(RequestStatus.PENDING);

        return toRequestResponse(
            requestRepository.saveAndFlush(request)
        );
    }

    // 2. View outgoing requests

    @Transactional(readOnly = true)
    public List<PurchaseRequestResponse> getOutgoingRequests(
            String email) {

        getActiveStudent(email);

        return requestRepository
            .findByBuyerEmailOrderByCreatedAtDesc(email)
            .stream()
            .map(this::toRequestResponse)
            .toList();
    }

    // 3. View incoming requests

    @Transactional(readOnly = true)
    public List<PurchaseRequestResponse> getIncomingRequests(
            String email) {

        getActiveStudent(email);

        return requestRepository
            .findByProductSellerEmailOrderByCreatedAtDesc(email)
            .stream()
            .map(this::toRequestResponse)
            .toList();
    }

    // 4. Accept request and reserve product

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public ExchangeResponse acceptRequest(
            Long requestId, String email) {

        Student seller = getActiveStudent(email);

        Product product = lockProductForRequest(requestId);
        PurchaseRequest request = lockRequest(requestId);

        validateSeller(product, seller);
        validatePendingRequest(request);

        if (product.getStatus() != ProductStatus.AVAILABLE) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Product is no longer available"
            );
        }

        if (request.getBuyer().getStatus()
                != AccountStatus.ACTIVE) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Buyer account is not active"
            );
        }

        request.setStatus(RequestStatus.ACCEPTED);
        request.setRespondedAt(LocalDateTime.now());

        product.setStatus(ProductStatus.RESERVED);

        List<PurchaseRequest> otherRequests =
            requestRepository.findByProductProductIdAndStatus(
                product.getProductId(),
                RequestStatus.PENDING
            );

        for (PurchaseRequest other : otherRequests) {
            if (!other.getRequestId().equals(requestId)) {
                other.setStatus(RequestStatus.REJECTED);
                other.setRespondedAt(LocalDateTime.now());
            }
        }

        Exchange exchange = new Exchange();

        exchange.setPurchaseRequest(request);
        exchange.setAgreedPrice(product.getPrice());
        exchange.setPickupLocation(product.getPickupLocation());
        exchange.setBuyerConfirmed(false);
        exchange.setSellerConfirmed(false);
        exchange.setStatus(ExchangeStatus.PENDING);

        return toExchangeResponse(
            exchangeRepository.saveAndFlush(exchange)
        );
    }

    // 5. Reject purchase request

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public PurchaseRequestResponse rejectRequest(
            Long requestId, String email) {

        Student seller = getActiveStudent(email);

        Product product = lockProductForRequest(requestId);
        PurchaseRequest request = lockRequest(requestId);

        validateSeller(product, seller);
        validatePendingRequest(request);

        request.setStatus(RequestStatus.REJECTED);
        request.setRespondedAt(LocalDateTime.now());

        return toRequestResponse(
            requestRepository.saveAndFlush(request)
        );
    }

    // 6. Cancel request or reservation

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public PurchaseRequestResponse cancelRequest(
            Long requestId, String email) {

        Student student = getActiveStudent(email);

        Product product = lockProductForRequest(requestId);
        PurchaseRequest request = lockRequest(requestId);

        boolean isBuyer = request.getBuyer()
            .getStudentId().equals(student.getStudentId());

        boolean isSeller = product.getSeller()
            .getStudentId().equals(student.getStudentId());

        if (!isBuyer && !isSeller) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "You are not part of this request"
            );
        }

        if (request.getStatus() == RequestStatus.PENDING) {

            if (!isBuyer) {
                throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Seller must reject a pending request"
                );
            }

        } else if (request.getStatus() == RequestStatus.ACCEPTED) {

            Exchange exchange = exchangeRepository
                .findByRequestIdForUpdate(requestId)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Exchange record not found"
                    )
                );

            if (exchange.getStatus() != ExchangeStatus.PENDING) {
                throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Exchange cannot be cancelled"
                );
            }

            if (exchange.isBuyerConfirmed()
                    || exchange.isSellerConfirmed()) {
                throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Exchange already has a confirmation"
                );
            }

            if (product.getStatus() != ProductStatus.RESERVED) {
                throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Product is not reserved"
                );
            }

            exchange.setStatus(ExchangeStatus.CANCELLED);
            product.setStatus(ProductStatus.AVAILABLE);

        } else {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Request cannot be cancelled"
            );
        }

        request.setStatus(RequestStatus.CANCELLED);
        request.setRespondedAt(LocalDateTime.now());

        return toRequestResponse(
            requestRepository.saveAndFlush(request)
        );
    }

    // 7. View my exchanges

    @Transactional(readOnly = true)
    public List<ExchangeResponse> getMyExchanges(String email) {

        getActiveStudent(email);

        return exchangeRepository.findMyExchanges(email)
            .stream()
            .map(this::toExchangeResponse)
            .toList();
    }

    // 8. View single exchange

    @Transactional(readOnly = true)
    public ExchangeResponse getExchange(
            Long exchangeId, String email) {

        Student student = getActiveStudent(email);

        Exchange exchange = exchangeRepository
            .findById(exchangeId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Exchange not found"
                )
            );

        validateParticipant(
            exchange.getPurchaseRequest(), student
        );

        return toExchangeResponse(exchange);
    }

    // 9. Confirm offline exchange

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public ExchangeResponse confirmExchange(
            Long exchangeId, String email) {

        Student student = getActiveStudent(email);

        Long requestId = exchangeRepository
            .findRequestId(exchangeId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Exchange not found"
                )
            );

        Product product = lockProductForRequest(requestId);
        PurchaseRequest request = lockRequest(requestId);

        Exchange exchange = exchangeRepository
            .findByIdForUpdate(exchangeId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Exchange not found"
                )
            );

        validateParticipant(request, student);

        if (exchange.getStatus() == ExchangeStatus.COMPLETED) {
            return toExchangeResponse(exchange);
        }

        if (exchange.getStatus() != ExchangeStatus.PENDING
                || request.getStatus() != RequestStatus.ACCEPTED
                || product.getStatus() != ProductStatus.RESERVED) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Exchange cannot be confirmed"
            );
        }

        boolean isBuyer = request.getBuyer()
            .getStudentId().equals(student.getStudentId());

        boolean isSeller = product.getSeller()
            .getStudentId().equals(student.getStudentId());

        if (isBuyer) {
            exchange.setBuyerConfirmed(true);
        }

        if (isSeller) {
            exchange.setSellerConfirmed(true);
        }

        if (exchange.isBuyerConfirmed()
                && exchange.isSellerConfirmed()) {

            exchange.setStatus(ExchangeStatus.COMPLETED);
            exchange.setCompletedAt(LocalDateTime.now());

            request.setStatus(RequestStatus.COMPLETED);
            product.setStatus(ProductStatus.SOLD);
        }

        return toExchangeResponse(
            exchangeRepository.saveAndFlush(exchange)
        );
    }

    // Helper methods

    private Student getActiveStudent(String email) {

        Student student = studentRepository
            .findByEmail(email)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Student not found"
                )
            );

        if (student.getStatus() != AccountStatus.ACTIVE) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Account is not active"
            );
        }

        return student;
    }

    private Product lockProduct(Long productId) {

        return productRepository
            .findByIdForUpdate(productId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product not found"
                )
            );
    }

    private Product lockProductForRequest(Long requestId) {

        Long productId = requestRepository
            .findProductId(requestId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Purchase request not found"
                )
            );

        return lockProduct(productId);
    }

    private PurchaseRequest lockRequest(Long requestId) {

        return requestRepository
            .findByIdForUpdate(requestId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Purchase request not found"
                )
            );
    }

    private void validateSeller(
            Product product, Student student) {

        if (!product.getSeller().getStudentId()
                .equals(student.getStudentId())) {

            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Only the product seller can perform this action"
            );
        }
    }

    private void validatePendingRequest(PurchaseRequest request) {

        if (request.getStatus() != RequestStatus.PENDING) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Request is not pending"
            );
        }
    }

    private void validateParticipant(
            PurchaseRequest request, Student student) {

        boolean isBuyer = request.getBuyer()
            .getStudentId().equals(student.getStudentId());

        boolean isSeller = request.getProduct()
            .getSeller().getStudentId()
            .equals(student.getStudentId());

        if (!isBuyer && !isSeller) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "You are not part of this exchange"
            );
        }
    }

    // Convert request entity to response DTO

    private PurchaseRequestResponse toRequestResponse(
            PurchaseRequest request) {

        Product product = request.getProduct();

        Long exchangeId = exchangeRepository
            .findByPurchaseRequestRequestId(request.getRequestId())
            .map(Exchange::getExchangeId)
            .orElse(null);

        return new PurchaseRequestResponse(

            request.getRequestId(),

            product.getProductId(),
            product.getTitle(),
            product.getImageUrl(),
            product.getPrice(),
            product.getStatus(),

            request.getBuyer().getStudentId(),
            request.getBuyer().getName(),

            product.getSeller().getStudentId(),
            product.getSeller().getName(),

            request.getMessage(),
            request.getStatus(),

            exchangeId,

            request.getCreatedAt(),
            request.getRespondedAt()
        );
    }

    // Convert exchange entity to response DTO

    private ExchangeResponse toExchangeResponse(Exchange exchange) {

        PurchaseRequest request = exchange.getPurchaseRequest();
        Product product = request.getProduct();
        Student buyer = request.getBuyer();
        Student seller = product.getSeller();

        return new ExchangeResponse(

            exchange.getExchangeId(),
            request.getRequestId(),

            product.getProductId(),
            product.getTitle(),
            product.getImageUrl(),

            buyer.getStudentId(),
            buyer.getName(),
            buyer.getEmail(),

            seller.getStudentId(),
            seller.getName(),
            seller.getEmail(),

            exchange.getAgreedPrice(),
            exchange.getPickupLocation(),

            exchange.isBuyerConfirmed(),
            exchange.isSellerConfirmed(),

            exchange.getStatus(),

            exchange.getCreatedAt(),
            exchange.getCompletedAt()
        );
    }
}
