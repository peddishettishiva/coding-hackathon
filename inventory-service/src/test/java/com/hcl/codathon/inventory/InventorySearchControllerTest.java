package com.hcl.codathon.inventory;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hcl.codathon.inventory.controller.InventorySearchController;
import com.hcl.codathon.inventory.request.InventorySearchRequest;
import com.hcl.codathon.inventory.response.InventorySearchResponse;
import com.hcl.codathon.inventory.service.InventoryService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(InventorySearchController.class)
class InventorySearchControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private InventoryService inventoryService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Should return inventories successfully")
    void shouldReturnInventoriesSuccessfully() throws Exception {

        InventorySearchRequest request =
                new InventorySearchRequest(
                        1L,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null
                );

        InventorySearchResponse response =
                new InventorySearchResponse(
                        1L,
                        "Dell Latitude 7440",
                        "Laptop",
                        "Business Laptop",
                        LocalDate.of(2025, 1, 15),
                        LocalDate.of(2028, 1, 15),
                        "Intel i7",
                        BigDecimal.valueOf(85000),
                        25,
                        "LAT7440",
                        "Dell Store",
                        "Chennai"
                );

        when(inventoryService.searchInventories(any()))
                .thenReturn(List.of(response));

        mockMvc.perform(post("/api/v1/inventories/search")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("SUCCESS"))
                .andExpect(jsonPath("$.totalRecords").value(1))
                .andExpect(jsonPath("$.data[0].id").value(1))
                .andExpect(jsonPath("$.data[0].name")
                        .value("Dell Latitude 7440"));

        verify(inventoryService)
                .searchInventories(any(InventorySearchRequest.class));
    }

    @Test
    @DisplayName("Should return empty inventory list")
    void shouldReturnEmptyInventoryList() throws Exception {

        when(inventoryService.searchInventories(any()))
                .thenReturn(List.of());

        mockMvc.perform(post("/api/v1/inventories/search")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("SUCCESS"))
                .andExpect(jsonPath("$.totalRecords").value(0))
                .andExpect(jsonPath("$.data").isArray());
    }
}

