package com.campusloop.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record PurchaseRequestDTO(

    @NotNull
    @Positive
    Long productId,

    @Size(max = 500)
    String message

) {}
