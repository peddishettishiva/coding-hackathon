package com.hcl.codathon.inventory.service;

import com.hcl.codathon.inventory.entity.InventoryEntity;
import com.hcl.codathon.inventory.repository.InventoryRepository;
import com.hcl.codathon.inventory.request.InventorySearchRequest;
import com.hcl.codathon.inventory.response.InventorySearchResponse;
import com.hcl.codathon.inventory.specification.InventorySpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository repository;

    @Override
    public List<InventorySearchResponse> searchInventories(
            InventorySearchRequest request) {

        Specification<InventoryEntity> specification = Specification.allOf();

        specification = specification
                .and(InventorySpecification.hasId(request.id()))
                .and(InventorySpecification.nameLike(request.name()))
                .and(InventorySpecification.hasCategory(request.category()))
                .and(InventorySpecification.hasSubCategory(request.subCategory()))
                .and(InventorySpecification.hasManufacturingDate(request.manufacturingDate()))
                .and(InventorySpecification.hasExpiryDate(request.expiryDate()))
                .and(InventorySpecification.specLike(request.specification()))
                .and(InventorySpecification.priceLessThanOrEqual(request.price()))
                .and(InventorySpecification.minStock(request.stock()))
                .and(InventorySpecification.hasModel(request.model()))
                .and(InventorySpecification.hasSeller(request.seller()))
                .and(InventorySpecification.hasLocation(request.location()));


        return repository.findAll(specification)
                .stream()
                .map(this::convert)
                .toList();
    }

    private InventorySearchResponse convert(
            InventoryEntity entity) {

        return new InventorySearchResponse(
                entity.getId(),
                entity.getName(),
                entity.getCategory(),
                entity.getSubCategory(),
                entity.getManufacturingDate(),
                entity.getExpiryDate(),
                entity.getSpecification(),
                entity.getPrice(),
                entity.getStock(),
                entity.getModel(),
                entity.getSeller(),
                entity.getLocation()
        );
    }
}