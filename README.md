# coding-hackathon
Search API for Inventory Search Management System

Overview

The Inventory Search Management System provides a RESTful Search API that allows users to search inventory records based on multiple optional filter criteria.

The API supports dynamic searching where:

All search parameters are optional.
Users can provide zero, one, or multiple filters.
Multiple filters are combined using AND conditions.
If no filters are provided, all inventory records are returned.
Only inventories matching all specified criteria are returned.

This implementation demonstrates scalable search capabilities using RestFulApI using Java, Spring Boot and Spring Data JPA.

In Spring Data JPA -> JPA Specification to build dynamic queries




Business Requirement

Build a Search API that returns inventory records based on user-provided filter criteria.

Search Behavior
Scenario	                Result
No filters provided	        Return all inventories
One filter provided	        Return matching inventories
Multiple filters provided	Apply AND conditions
No matching inventory	    Return empty list



CREATE TABLE inventory_table (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    category VARCHAR(100),
    sub_category VARCHAR(100),
    manufacturing_date DATE,
    expiry_date DATE,
    specification VARCHAR(500),
    price DECIMAL(15,2),
    stock INT,
    model VARCHAR(100),
    seller VARCHAR(255),
    location VARCHAR(255)
);


INSERT INTO inventory_table
(name, category, sub_category, manufacturing_date, expiry_date, specification, price, stock, model, seller, location)
VALUES
('Dell Latitude 7440','Laptop','Business Laptop','2025-01-15','2028-01-15','Intel i7,16GB RAM,512GB SSD',85000.00,25,'LAT7440','Dell Store','Chennai'),

('HP EliteBook 840','Laptop','Business Laptop','2025-02-10','2028-02-10','Intel i5,16GB RAM,512GB SSD',72000.00,18,'EB840','HP World','Bangalore'),

('Lenovo ThinkPad X1','Laptop','Premium Laptop','2025-01-25','2028-01-25','Intel i7,32GB RAM,1TB SSD',120000.00,10,'TPX1','Lenovo Store','Hyderabad'),

('Samsung Galaxy S25','Mobile','Smartphone','2025-03-01','2027-03-01','256GB Storage,12GB RAM',95000.00,40,'SM-S25','Samsung Store','Chennai'),

('Apple iPhone 17','Mobile','Smartphone','2025-04-01','2027-04-01','256GB Storage,A19 Chip',125000.00,15,'IP17','Apple Premium Reseller','Mumbai'),

('OnePlus 14','Mobile','Smartphone','2025-03-10','2027-03-10','256GB Storage,16GB RAM',65000.00,30,'OP14','OnePlus Store','Bangalore'),

('LG UltraWide Monitor','Monitor','LED Monitor','2025-01-20','2030-01-20','34 Inch,QHD Display',35000.00,12,'LG34UW','LG Electronics','Pune'),

('Samsung Odyssey G7','Monitor','Gaming Monitor','2025-02-01','2030-02-01','32 Inch,240Hz',48000.00,8,'ODG7','Samsung Store','Delhi'),

('Logitech MX Master 3S','Accessories','Mouse','2025-05-01','2030-05-01','Wireless Mouse',9500.00,75,'MX3S','Logitech Store','Chennai'),

('Apple Magic Keyboard','Accessories','Keyboard','2025-04-15','2030-04-15','Wireless Keyboard',12000.00,50,'MK2025','Apple Premium Reseller','Mumbai');






