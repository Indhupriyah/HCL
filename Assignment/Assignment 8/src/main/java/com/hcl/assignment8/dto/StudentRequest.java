package com.hcl.assignment8.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record StudentRequest(
        @NotBlank(message = "Student name is required")
        String name,

        @Min(value = 0, message = "Marks cannot be less than 0")
        @Max(value = 100, message = "Marks cannot exceed 100")
        int marks
) {
}
