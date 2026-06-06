package com.hcl.codathon.inventory.utils;

import java.time.Instant;

public record ApiResponse<T>(
        Instant timestamp,
        String status,
        Integer totalRecords,
        T data
) {
}