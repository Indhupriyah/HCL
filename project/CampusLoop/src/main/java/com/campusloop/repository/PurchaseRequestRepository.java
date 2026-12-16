package com.campusloop.repository;

import com.campusloop.entity.PurchaseRequest;
import com.campusloop.enums.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;

public interface PurchaseRequestRepository
        extends JpaRepository<PurchaseRequest, Long> {

    boolean existsByBuyerStudentIdAndProductProductIdAndStatus(
        Long buyerId,
        Long productId,
        RequestStatus status
    );

    List<PurchaseRequest>
        findByBuyerEmailOrderByCreatedAtDesc(String email);

    List<PurchaseRequest>
        findByProductSellerEmailOrderByCreatedAtDesc(String email);

    List<PurchaseRequest>
        findByProductProductIdAndStatus(
            Long productId,
            RequestStatus status
        );

    @Query("""
        SELECT r.product.productId
        FROM PurchaseRequest r
        WHERE r.requestId = :id
        """)
    Optional<Long> findProductId(@Param("id") Long requestId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT r FROM PurchaseRequest r
        WHERE r.requestId = :id
        """)
    Optional<PurchaseRequest> findByIdForUpdate(
        @Param("id") Long requestId
    );
}
