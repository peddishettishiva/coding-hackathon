package com.hcl.codathon.inventory.specification;

import com.hcl.codathon.inventory.entity.InventoryEntity;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.time.LocalDate;

public class InventorySpecification {

    public static Specification<InventoryEntity> nameLike(String name) {
        return (root, query, cb) -> name == null ? null :
                cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }
    public static Specification<InventoryEntity> hasId(Long id) {
        return (root, query, cb) ->
                id == null ? null :
                        cb.equal(root.get("id"), id);
    }

    public static Specification<InventoryEntity> hasCategory(String category) {
        return (root, query, cb) -> category == null ? null :
                cb.equal(root.get("category"), category);
    }

    public static Specification<InventoryEntity> hasSubCategory(String subCategory) {
        return (root, query, cb) -> subCategory == null ? null :
                cb.equal(root.get("subCategory"), subCategory);
    }

    public static Specification<InventoryEntity> hasManufacturingDate(LocalDate date) {
        return (root, query, cb) -> date == null ? null :
                cb.equal(root.get("manufacturingDate"), date);
    }

    public static Specification<InventoryEntity> hasExpiryDate(LocalDate date) {
        return (root, query, cb) -> date == null ? null :
                cb.equal(root.get("expiryDate"), date);
    }

    public static Specification<InventoryEntity> specLike(String spec) {
        return (root, query, cb) -> spec == null ? null :
                cb.like(cb.lower(root.get("specification")), "%" + spec.toLowerCase() + "%");
    }

    public static Specification<InventoryEntity> priceLessThanOrEqual(BigDecimal price) {
        return (root, query, cb) -> price == null ? null :
                cb.lessThanOrEqualTo(root.get("price"), price);
    }

    public static Specification<InventoryEntity> minStock(Integer stock) {
        return (root, query, cb) -> stock == null ? null :
                cb.greaterThanOrEqualTo(root.get("stock"), stock);
    }

    public static Specification<InventoryEntity> hasModel(String model) {
        return (root, query, cb) -> model == null ? null :
                cb.equal(root.get("model"), model);
    }

    public static Specification<InventoryEntity> hasSeller(String seller) {
        return (root, query, cb) -> seller == null ? null :
                cb.equal(root.get("seller"), seller);
    }

    public static Specification<InventoryEntity> hasLocation(String location) {
        return (root, query, cb) -> location == null ? null :
                cb.equal(root.get("location"), location);
    }
}
