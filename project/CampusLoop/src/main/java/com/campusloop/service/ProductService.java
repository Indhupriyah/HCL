
package com.campusloop.service;

import com.campusloop.dto.ProductRequest;
import com.campusloop.dto.ProductResponse;
import com.campusloop.entity.*;
import com.campusloop.enums.*;
import com.campusloop.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final StudentRepository studentRepository;
    private final ImageService imageService;

    public ProductService(
            ProductRepository productRepository,
            CategoryRepository categoryRepository,
            StudentRepository studentRepository,
            ImageService imageService) {

        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.studentRepository = studentRepository;
        this.imageService = imageService;
    }

    // CREATE PRODUCT

    @Transactional
    public ProductResponse createProduct(
            ProductRequest request, String email) {

        Student seller = getActiveStudent(email);

        Product product = new Product();

        product.setSeller(seller);
        product.setStatus(ProductStatus.AVAILABLE);

        applyRequest(product, request);

        return toResponse(
            productRepository.saveAndFlush(product)
        );
    }

    // SEARCH AND FILTER PRODUCTS

    @Transactional(readOnly = true)
    public List<ProductResponse> getProducts(
            String search,
            Long categoryId,
            ProductCondition condition,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            int page,
            int size) {

        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Invalid pagination values"
            );
        }

        if ((minPrice != null && minPrice.signum() < 0)
                || (maxPrice != null && maxPrice.signum() < 0)
                || (minPrice != null && maxPrice != null
                    && minPrice.compareTo(maxPrice) > 0)) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Invalid price range"
            );
        }

        Specification<Product> spec =
            (root, query, cb) ->
                cb.equal(
                    root.get("status"),
                    ProductStatus.AVAILABLE
                );

        if (search != null && !search.isBlank()) {

            String keyword = "%" +
                search.trim().toLowerCase(Locale.ROOT) + "%";

            spec = spec.and((root, query, cb) ->
                cb.or(
                    cb.like(cb.lower(root.get("title")), keyword),
                    cb.like(cb.lower(root.get("description")), keyword)
                )
            );
        }

        if (categoryId != null) {
            spec = spec.and((root, query, cb) ->
                cb.equal(
                    root.get("category").get("categoryId"),
                    categoryId
                )
            );
        }

        if (condition != null) {
            spec = spec.and((root, query, cb) ->
                cb.equal(root.get("productCondition"), condition)
            );
        }

        if (minPrice != null) {
            spec = spec.and((root, query, cb) ->
                cb.greaterThanOrEqualTo(
                    root.<BigDecimal>get("price"), minPrice
                )
            );
        }

        if (maxPrice != null) {
            spec = spec.and((root, query, cb) ->
                cb.lessThanOrEqualTo(
                    root.<BigDecimal>get("price"), maxPrice
                )
            );
        }

        return productRepository.findAll(
                spec,
                PageRequest.of(
                    page,
                    size,
                    Sort.by("createdAt").descending()
                )
            )
            .getContent()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    // GET SINGLE PRODUCT

    @Transactional(readOnly = true)
    public ProductResponse getProduct(Long id) {

        Product product = findProduct(id);

        if (product.getStatus() == ProductStatus.REMOVED) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Product not found"
            );
        }

        return toResponse(product);
    }

    // GET MY LISTINGS

    @Transactional(readOnly = true)
    public List<ProductResponse> getMyProducts(String email) {

        getActiveStudent(email);

        return productRepository
            .findBySellerEmailAndStatusNotOrderByCreatedAtDesc(
                email, ProductStatus.REMOVED
            )
            .stream()
            .map(this::toResponse)
            .toList();
    }

    // UPDATE PRODUCT

    @Transactional
    public ProductResponse updateProduct(
            Long id, ProductRequest request, String email) {

        Product product = findProductForUpdate(id);

        validateOwner(product, email);
        validateEditable(product);

        applyRequest(product, request);

        return toResponse(
            productRepository.saveAndFlush(product)
        );
    }

    // REMOVE PRODUCT

    @Transactional
    public void deleteProduct(Long id, String email) {

        Product product = findProductForUpdate(id);

        validateOwner(product, email);
        validateEditable(product);

        product.setStatus(ProductStatus.REMOVED);

        productRepository.save(product);
    }

    // UPLOAD PRODUCT IMAGE

    @Transactional
    public ProductResponse uploadProductImage(
            Long id, MultipartFile file, String email) {

        Product product = findProductForUpdate(id);

        validateOwner(product, email);
        validateEditable(product);

        String imageUrl = imageService.uploadImage(file);

        product.setImageUrl(imageUrl);

        return toResponse(
            productRepository.saveAndFlush(product)
        );
    }

    // HELPER METHODS

    private Student getActiveStudent(String email) {

        Student student = studentRepository.findByEmail(email)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Student not found"
            ));

        if (student.getStatus() != AccountStatus.ACTIVE) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Account is not active"
            );
        }

        return student;
    }

    private Product findProduct(Long id) {

        return productRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Product not found"
            ));
    }

    private Product findProductForUpdate(Long id) {

        return productRepository.findByIdForUpdate(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Product not found"
            ));
    }

    private void validateOwner(Product product, String email) {

        Student student = getActiveStudent(email);

        if (!product.getSeller().getStudentId()
                .equals(student.getStudentId())) {

            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "You can only manage your own products"
            );
        }
    }

    private void validateEditable(Product product) {

        if (product.getStatus() != ProductStatus.AVAILABLE) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Only available products can be modified"
            );
        }
    }

    private void applyRequest(
            Product product, ProductRequest request) {

        Category category = categoryRepository
            .findById(request.categoryId())
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Invalid category"
            ));

        if (request.originalPrice() != null
                && request.originalPrice()
                    .compareTo(request.price()) < 0) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Original price cannot be below selling price"
            );
        }

        product.setCategory(category);
        product.setTitle(request.title().trim());
        product.setDescription(request.description().trim());
        product.setPrice(request.price());
        product.setOriginalPrice(request.originalPrice());
        product.setProductCondition(request.productCondition());
        product.setPickupLocation(request.pickupLocation().trim());
    }

    private ProductResponse toResponse(Product product) {

        return new ProductResponse(
            product.getProductId(),
            product.getTitle(),
            product.getDescription(),
            product.getPrice(),
            product.getOriginalPrice(),

            product.getCategory().getCategoryId(),
            product.getCategory().getCategoryName(),

            product.getSeller().getStudentId(),
            product.getSeller().getName(),

            product.getProductCondition(),
            product.getImageUrl(),
            product.getPickupLocation(),
            product.getStatus(),

            product.getCreatedAt(),
            product.getUpdatedAt()
        );
    }
}
