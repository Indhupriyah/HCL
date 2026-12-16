package com.campusloop.repository;

import com.campusloop.entity.Exchange;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;

public interface ExchangeRepository
        extends JpaRepository<Exchange, Long> {

    Optional<Exchange> findByPurchaseRequestRequestId(
        Long requestId
    );

    @Query("""
        SELECT e FROM Exchange e
        WHERE e.purchaseRequest.buyer.email = :email
        OR e.purchaseRequest.product.seller.email = :email
        ORDER BY e.createdAt DESC
        """)
    List<Exchange> findMyExchanges(@Param("email") String email);

    @Query("""
        SELECT e.purchaseRequest.requestId
        FROM Exchange e
        WHERE e.exchangeId = :id
        """)
    Optional<Long> findRequestId(@Param("id") Long exchangeId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT e FROM Exchange e
        WHERE e.exchangeId = :id
        """)
    Optional<Exchange> findByIdForUpdate(
        @Param("id") Long exchangeId
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT e FROM Exchange e
        WHERE e.purchaseRequest.requestId = :id
        """)
    Optional<Exchange> findByRequestIdForUpdate(
        @Param("id") Long requestId
    );
}
