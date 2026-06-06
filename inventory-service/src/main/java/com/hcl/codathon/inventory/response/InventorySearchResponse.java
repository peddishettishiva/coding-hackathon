package com.hcl.codathon.inventory.response;

import java.math.BigDecimal;
import java.time.LocalDate;

public record InventorySearchResponse(

        Long id,
        String name,
        String category,
        String subCategory,
        LocalDate manufacturingDate,
        LocalDate expiryDate,
        String specification,
        BigDecimal price,
        Integer stock,
        String model,
        String seller,
        String location

) {
}