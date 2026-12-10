package com.angel.springbootlearning.persistence4.ex55.specification;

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
    
}
