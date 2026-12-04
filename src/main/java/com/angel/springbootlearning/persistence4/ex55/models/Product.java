
/*
 * Exercise 55 - Advanced Product Inventory Management
 * Purpose: Define a Product entity for advanced JPA queries,
 * sorting, pagination, dynamic filtering, and transactions.
 * URLs: http://localhost:8080/app/ex55/products (planned).
 */
 
package com.angel.springbootlearning.persistence4.ex55.models;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table 
@Entity(name="product55")
public class Product {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String name;

    @Column(nullable=false, unique=true)
    private String sku;  // Stock Keeping Unit - Porduct unique code

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private Category category;

    @Column(nullable=false, precision=12, scale=2)
    private BigDecimal price;

    @Column(nullable=false)
    private Integer stock;

    // Required by JPA to instantiate the entity.
    protected Product() {}

    public Product(String name, String sku, Category category, BigDecimal price, Integer stock) {
        this.name = name;
        this.sku = sku;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Category getCategory() { return category; }
    public String getSku() { return sku; }
    public BigDecimal getPrice() { return price; }
    public Integer getStock() { return stock; }

    public void setName(String name) { this.name = name; }
    public void setCategory(Category category) { this.category = category; }
    public void setSku(String sku) { this.sku = sku; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public void setStock(Integer stock) { this.stock = stock; }

}
