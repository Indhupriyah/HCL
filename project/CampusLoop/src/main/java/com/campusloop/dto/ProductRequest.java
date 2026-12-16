
package com.campusloop.dto;

import com.campusloop.enums.ProductCondition;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(

    @NotBlank(message = "Title is required")
    @Size(max = 150)
    String title,

    @NotBlank(message = "Description is required")
    @Size(max = 5000)
    String description,

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.00")
    @Digits(integer = 8, fraction = 2)
    BigDecimal price,

    @DecimalMin(value = "0.00")
    @Digits(integer = 8, fraction = 2)
    BigDecimal originalPrice,

    @NotNull(message = "Category is required")
    @Positive
    Long categoryId,

    @NotNull(message = "Product condition is required")
    ProductCondition productCondition,

    @NotBlank(message = "Pickup location is required")
    @Size(max = 150)
    String pickupLocation

) {
}

