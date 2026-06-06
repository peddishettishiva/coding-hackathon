package com.hcl.codathon.inventory.request;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record InventorySearchRequest(
        @Positive(message = "Id must be greater than 0")
        Long id,

        @Size(max = 100, message = "Name cannot exceed 100 characters")
        String name,
        String category,
        String subCategory,
        LocalDate manufacturingDate,
        LocalDate expiryDate,
        String specification,
        @PositiveOrZero(message = "Price cannot be negative")
        BigDecimal price,
        Integer stock,
        String model,
        String seller,
        String location

) {
}

