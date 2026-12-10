package com.angel.springbootlearning.persistence4.ex55.specification;

import org.springframework.data.jpa.domain.Specification;

import com.angel.springbootlearning.persistence4.ex55.models.Category;
import com.angel.springbootlearning.persistence4.ex55.models.Product;

public class ProductSpecification {

    // Build a filtering condition based on the product category
    public static Specification<Product> hasCategory(Category category) {

        return (root, query, criteriaBuilder) -> 
            criteriaBuilder.equal(root.get("category"), category);
    }
    
}
