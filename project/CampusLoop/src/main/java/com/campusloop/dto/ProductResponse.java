
package com.campusloop.dto;

import com.campusloop.enums.ProductCondition;
import com.campusloop.enums.ProductStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse(

    Long productId,
    String title,
    String description,
    BigDecimal price,
    BigDecimal originalPrice,

    Long categoryId,
    String categoryName,

    Long sellerId,
    String sellerName,

    ProductCondition productCondition,
    String imageUrl,
    String pickupLocation,
    ProductStatus status,

    LocalDateTime createdAt,
    LocalDateTime updatedAt

) {
}

