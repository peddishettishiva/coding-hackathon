package com.hcl.codathon.inventory.controller;


import com.hcl.codathon.inventory.request.InventorySearchRequest;
import com.hcl.codathon.inventory.response.InventorySearchResponse;
import com.hcl.codathon.inventory.service.InventoryService;
import com.hcl.codathon.inventory.utils.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/inventories")
public class InventorySearchController {
    private final InventoryService inventoryService;

    public InventorySearchController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/search")
    public ApiResponse<List<InventorySearchResponse>> searchInventories(
            @Valid @RequestBody InventorySearchRequest request) {
        var inventories = inventoryService.searchInventories(request);
        return new ApiResponse<>(
                Instant.now(),
                "SUCCESS",
                inventories.size(),
                inventories
        );
    }
}
