/*
 * Exercise 55 - Advanced Product Inventory Management
 * Purpose: Expose REST endpoints for product inventory management.
 * URLs: http://localhost:8080/app/ex55/products
 */

package com.angel.springbootlearning.persistence4.ex55.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.angel.springbootlearning.persistence4.ex55.dto.InventoryStatisticsResponse;
import com.angel.springbootlearning.persistence4.ex55.dto.ListProductResponse;
import com.angel.springbootlearning.persistence4.ex55.dto.ProductRequest;
import com.angel.springbootlearning.persistence4.ex55.dto.ProductResponse;
import com.angel.springbootlearning.persistence4.ex55.dto.ProductSearchRequest;
import com.angel.springbootlearning.persistence4.ex55.models.Category;
import com.angel.springbootlearning.persistence4.ex55.service.ProductService;

@RestController 
@RequestMapping("/app/ex55/products") 
public class ProductController {

    private final ProductService service;
    
    public ProductController(ProductService service) { this.service = service; }

    @PostMapping 
    public ResponseEntity<ProductResponse>     createProduct(@RequestBody ProductRequest request) { return ResponseEntity.status(HttpStatus.CREATED).body(service.createProduct(request)); }

    @GetMapping
    public ResponseEntity<ListProductResponse> getAllProducts() { return ResponseEntity.ok(service.getAllProducts()); }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse>     getProductById(@PathVariable Long id) { return ResponseEntity.ok(service.getProductById(id)); }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse>     updateProduct(@PathVariable Long id, @RequestBody ProductRequest request) { return ResponseEntity.ok(service.updateProduct(id, request)); }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductResponse>     patchProduct(@PathVariable Long id, @RequestBody ProductRequest request) { return ResponseEntity.ok(service.patchProduct(id, request)); }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ProductResponse>     deleteProductById(@PathVariable Long id) { return ResponseEntity.ok(service.deleteProductById(id)); }
    
    @GetMapping("/low-stock")
    public ResponseEntity<ListProductResponse> getLowStockProducts(@RequestParam Integer threshold) { return ResponseEntity.ok(service.getLowStockProducts(threshold)); }

    @GetMapping("/inventory-value")
    public ResponseEntity<BigDecimal>          getTotalInventoryValue() { return ResponseEntity.ok(service.getTotalInventoryValue()); }

    @GetMapping(value = "/inventory-value", params= "category")    
    public ResponseEntity<BigDecimal>          getTotalValueByCategory(@RequestParam Category category) { return ResponseEntity.ok(service.getTotalValueByCategory(category)); }

    @GetMapping("above-average-price")
    public ResponseEntity<ListProductResponse> getProductsAboveAvgPrice() { return ResponseEntity.ok(service.getProductsAboveAvgPrice()); }

    @GetMapping(value="/statistics")
    public ResponseEntity<List<InventoryStatisticsResponse>> getInventoryStatisticsByCategory() { return  ResponseEntity.ok(service.getInventoryStatisticsByCategory()); }

    @GetMapping(value="/statistics", params="minimumStock")
    public ResponseEntity<List<InventoryStatisticsResponse>> getCategoriesBelowMinimumStock(@RequestParam Integer minimumStock) { return ResponseEntity.ok(service.getCategoriesBelowMinimumStock(minimumStock)); }

    @GetMapping("/sorted")
    public ResponseEntity<ListProductResponse> getSortedProducts(
            @RequestParam String sortBy,
            @RequestParam Sort.Direction direction) {
        return ResponseEntity.ok(service.getSortedProducts(sortBy, direction)); }

    @GetMapping("/paginated")
    public ResponseEntity<Page<ProductResponse>> getPaginatedProducts(
            @RequestParam int page,
            @RequestParam int size) {
        return ResponseEntity.ok(service.getPaginatedProducts(page, size)); 
    }

    @GetMapping("/paginated-sorted")
    public ResponseEntity<Page<ProductResponse>> getPaginatedSortedProducts(
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="5") int size, 
            @RequestParam(defaultValue="name") String sortBy,
            @RequestParam(defaultValue="ASC") Sort.Direction direction) {

        return ResponseEntity.ok(service.getPaginatedSortedProducts(page, size, sortBy, direction));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<ProductResponse>> searchProducts(
        @ModelAttribute ProductSearchRequest request,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "name") String sortBy,
        @RequestParam(defaultValue = "ASC") Sort.Direction direction
    ) {
        return ResponseEntity.ok(service.searchProducts(request, page, size, sortBy, direction));
    }

    @PostMapping("/batch")
    public ResponseEntity<ListProductResponse> createProduct( @RequestBody List<ProductRequest> request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createProduct(request));
    }
    
}