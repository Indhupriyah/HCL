package com.campusloop.dto;

import com.campusloop.enums.ExchangeStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ExchangeResponse(

    Long exchangeId,
    Long requestId,

    Long productId,
    String productTitle,
    String imageUrl,

    Long buyerId,
    String buyerName,
    String buyerEmail,

    Long sellerId,
    String sellerName,
    String sellerEmail,

    BigDecimal agreedPrice,
    String pickupLocation,

    boolean buyerConfirmed,
    boolean sellerConfirmed,

    ExchangeStatus status,

    LocalDateTime createdAt,
    LocalDateTime completedAt

) {}
