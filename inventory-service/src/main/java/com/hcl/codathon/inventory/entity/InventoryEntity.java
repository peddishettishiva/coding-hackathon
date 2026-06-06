package com.hcl.codathon.inventory.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "inventory_table")
@Getter
@Setter
public class InventoryEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String name;
        private String category;
        @Column(name = "sub_category")
        private String subCategory;
        @Column(name = "manufacturing_date")
        private LocalDate manufacturingDate;
        @Column(name = "expiry_date")
        private LocalDate expiryDate;
        private String specification;
        private BigDecimal price;
        private Integer stock;
        private String model;
        private String seller;
        private String location;


}
