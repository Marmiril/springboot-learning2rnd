package com.angel.springbootlearning.persistence4.ex55.specification;

import java.math.BigDecimal;
import java.util.Locale;

import org.springframework.data.jpa.domain.Specification;

import com.angel.springbootlearning.persistence4.ex55.models.Category;
import com.angel.springbootlearning.persistence4.ex55.models.Product;

public class ProductSpecification {

    // Build a filtering condition based on the product category
    public static Specification<Product> hasCategory(Category category) {

        return (root, query, criteriaBuilder) -> 
            criteriaBuilder.equal(root.get("category"), category);
    }

    // Search for products containing the given name, ignoring case
    public static Specification<Product> containsName(String name) {
        return (root, query, criteriaBuilder) -> 
            criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("name")),
                    "%" + name.toLowerCase(Locale.ROOT) + "%"
            );
    }
    
    // Search products by minimum price.
    public static Specification<Product> hasMinPrice(BigDecimal minPrice) {
        return (root, query, criteriaBuilder) ->
            criteriaBuilder.greaterThanOrEqualTo(root.get("price"), minPrice);
    }

    // Filter products by maximun price
    public static Specification<Product> hasMaxPrice(BigDecimal maxPrice) {
        return (root, query, criteriaBuilder) -> 
            criteriaBuilder.lessThanOrEqualTo(root.get("price"), maxPrice);
    }

    // Filter products by minimum stock
    public static Specification<Product> hasMinStock(Integer minStock) {
        return (root, query, criteriaBuilder) ->
            criteriaBuilder.greaterThanOrEqualTo(root.get("stock"), minStock);
    }

    // Products by maximum stock
     public static Specification<Product> hasMaxStock(Integer maxStock) {
        return (root, query, criteriaBuilder) ->
            criteriaBuilder.lessThanOrEqualTo(root.get("stock"), maxStock);
     }
}
