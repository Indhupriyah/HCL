package com.campusloop.dto;

import com.campusloop.enums.RequestStatus;
import com.campusloop.enums.ProductStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PurchaseRequestResponse(

    Long requestId,

    Long productId,
    String productTitle,
    String imageUrl,
    BigDecimal price,
    ProductStatus productStatus,

    Long buyerId,
    String buyerName,

    Long sellerId,
    String sellerName,

    String message,
    RequestStatus status,

    Long exchangeId,

    LocalDateTime createdAt,
    LocalDateTime respondedAt

) {}
