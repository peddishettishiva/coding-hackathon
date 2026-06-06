package com.hcl.codathon.inventory.service;

import com.hcl.codathon.inventory.request.InventorySearchRequest;
import com.hcl.codathon.inventory.response.InventorySearchResponse;

import java.util.List;

public interface InventoryService {
    List<InventorySearchResponse> searchInventories(InventorySearchRequest request);
}
