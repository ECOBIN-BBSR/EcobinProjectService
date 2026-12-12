package com.ecobin.product_service.dto;

import com.ecobin.product_service.enums.ProductCategory;
import jakarta.validation.constraints.*;
import org.springframework.cglib.core.Local;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductRequest(

        @NotBlank
        String name,

        @NotBlank
        String description,

        @NotNull
        ProductCategory category,

        String brand,

        String model,

        LocalDateTime bidDeadline,

        @NotBlank
        String condition,

        @NotNull
        @Min(1)
        Integer quantity

) {}