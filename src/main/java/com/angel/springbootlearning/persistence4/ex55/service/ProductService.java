/*
 * Exercise 55 - Advanced Product Inventory Management
 * Purpose: Manage product inventory and enforce business rules.
 * URLs: http://localhost:8080/app/ex55/products (planned).
 */

package com.angel.springbootlearning.persistence4.ex55.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.transaction.annotation.Transactional;


import com.angel.springbootlearning.persistence4.ex55.specification.ProductSpecification;
import com.angel.springbootlearning.persistence4.ex55.dto.InventoryStatisticsResponse;
import com.angel.springbootlearning.persistence4.ex55.dto.ListProductResponse;
import com.angel.springbootlearning.persistence4.ex55.dto.ProductRequest;
import com.angel.springbootlearning.persistence4.ex55.dto.ProductResponse;
import com.angel.springbootlearning.persistence4.ex55.dto.ProductSearchRequest;
import com.angel.springbootlearning.persistence4.ex55.exception.DuplicateProduct;
import com.angel.springbootlearning.persistence4.ex55.exception.InvalidProduct;
import com.angel.springbootlearning.persistence4.ex55.exception.ProductNotFound;
import com.angel.springbootlearning.persistence4.ex55.mapper.ProductMapper;
import com.angel.springbootlearning.persistence4.ex55.models.Category;
import com.angel.springbootlearning.persistence4.ex55.models.Product;
import com.angel.springbootlearning.persistence4.ex55.repository.ProductRepository;

@Service 
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("name", "price", "stock", "category");


    public ProductService(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public ProductResponse createProduct(ProductRequest request) {
        validateRequest(request);
        
       // String sku = request.sku().trim().toUpperCase(Locale.ROOT);
        if (repository.existsBySkuIgnoreCase(request.sku().trim())) { throw new DuplicateProduct("Product SKU already exists!"); }

        Product product = mapper.toModel(request);

        Product savedProduct = repository.save(product);

        return new ProductResponse(
            mapper.toResponse(savedProduct),
            "Product created successfully!"
        );
    }

    public ListProductResponse getAllProducts() {
        List<ProductResponse> products = repository.findAll().stream().map(product -> new ProductResponse(mapper.toResponse(product), "Product found successfully!")).toList();
        return new ListProductResponse(products);
    }

    public ProductResponse getProductById(Long id) {
        Product product = getById(id);
        return new ProductResponse(mapper.toResponse(product), "Product found successfully!");
    }

    public ProductResponse updateProduct(Long id, ProductRequest request) {
        validateRequest(request);
        Product product = getById(id);

        String sku = request.sku().trim().toUpperCase(Locale.ROOT);

        // Check for duplicate SKUs excluding the current product
        if (repository.existsBySkuIgnoreCaseAndIdNot(sku, id)) { throw new DuplicateProduct("Product SKU already exists!"); }

        product.setName(request.name().trim());
        product.setSku(sku);
        product.setCategory(request.category());
        product.setPrice(request.price());
        product.setStock(request.stock());

        Product updatedProduct = repository.save(product);

        return new ProductResponse(mapper.toResponse(updatedProduct), "Product updated successfully!");
    }

    public ProductResponse patchProduct(Long id, ProductRequest request) {
        Product product = getById(id);

        if (request == null || (
            request.name() == null &&
            request.sku() == null &&
            request.category() == null &&
            request.price() == null &&
            request.stock() == null
        )) { throw new InvalidProduct("At least one field is required!"); }

        if (request.name() != null) { 
            validateFields(request.name(), "name");
            product.setName(request.name().trim());
        }
        if (request.sku() != null) {
            validateFields(request.sku(), "sku");
            String sku = request.sku().trim().toUpperCase(Locale.ROOT);
            if (repository.existsBySkuIgnoreCaseAndIdNot(sku, id)) { throw new DuplicateProduct("Product SKU already exists!"); }
            product.setSku(sku);
        }
        if (request.category() != null) {
            validateFields(request.category(), "category");
            product.setCategory(request.category());
        }
        if (request.price() != null) {
            validateFields(request.price(), "price");
            product.setPrice(request.price());
        }
        if (request.stock() != null) {
            validateFields(request.stock(), "stock");
            product.setStock(request.stock());
        }

        Product updatedProduct = repository.save(product);

        return new ProductResponse(
            mapper.toResponse(updatedProduct),
            "Product updated successfully!"
        );
    }

    public ProductResponse deleteProductById(Long id) {
        Product product = getById(id);

        repository.delete(product);

        return new ProductResponse(
            mapper.toResponse(product),
            "Product with id: " + id + " deleted successfully!"
        );
    }

    //////////// PERSONALIZED METHODS ///////////
    public ListProductResponse getLowStockProducts(Integer threshold)  {
        validateFields(threshold, "stock");
        List<ProductResponse> products = repository.findLowStockProducts(threshold).stream().map(product -> new ProductResponse(mapper.toResponse(product), "Product found successfully!")).toList();
        return new ListProductResponse(products);
    }

    public BigDecimal getTotalInventoryValue() { return repository.calculateTotalInventoryValue(); }
    
    public BigDecimal getTotalValueByCategory(Category category) { return repository.calculateInventoryValueByCategory(category); }

    public ListProductResponse getProductsAboveAvgPrice() { 
        List<ProductResponse> products = repository.findProductsAboveAveragePrice().stream()
            .map(product -> new ProductResponse(
                mapper.toResponse(product),
                "Product found successfully!"))
            .toList();
        return new ListProductResponse(products);
    }

    public List<InventoryStatisticsResponse> getInventoryStatisticsByCategory() { return repository.getInventoryStatisticsByCategory(); }

    public List<InventoryStatisticsResponse> getCategoriesBelowMinimumStock(Integer minimumStock) { 
        validateFields(minimumStock, "stock");
        return repository.findCategoriesBelowMinimumStock(minimumStock);
    }

    // Sort sort = Sort.by(Sort.Direction.ASC, "price");
    public ListProductResponse getSortedProducts(String sortBy, Sort.Direction direction) {
       
        // Ensure that the request sorting field is allowed
        if (sortBy == null || !ALLOWED_SORT_FIELDS.contains(sortBy)) { throw new InvalidProduct("Invalid sorting field: " + sortBy); }
       
        // Build the sorting criteria dynamically
        Sort sort = Sort.by(direction, sortBy);

        List<ProductResponse> products = repository.findAll(sort).stream()
            .map(product -> new ProductResponse(
                mapper.toResponse(product),
                "Product found successfully!"))
            .toList();  
        return new ListProductResponse(products);
    }

    public Page<ProductResponse> getPaginatedProducts(int page, int size) {
        validateFields(page, "page");
        validateFields(size, "size");
        
        // Build the pagination criteria
        Pageable pageable = PageRequest.of(page, size); // Page dispone de su propio método map(), por lo que no necesitamos utilizar stream() ni toList().
        return repository.findAll(pageable)
            .map(product -> new ProductResponse(
                mapper.toResponse(product),
                "Product found successfully!"
            ));
    }

    public Page<ProductResponse> getPaginatedSortedProducts(int page, int size, String sortBy, Sort.Direction direction) {
        validateFields(page, "page");
        validateFields(size, "size");

        if (sortBy == null || !ALLOWED_SORT_FIELDS.contains(sortBy)) { throw new InvalidProduct("Invalid sorting field"); }

        // Combine pagination and sorting criteria
        Sort sort = Sort.by(direction, sortBy).and(Sort.by("id"));
        Pageable pageable = PageRequest.of(page, size, sort);

        return repository.findAll(pageable)
            .map(product -> new ProductResponse(
                mapper.toResponse(product),
                "Product found successfully!"
            ));
    }

    public Page<ProductResponse> searchProducts(
        ProductSearchRequest request,
        int page, 
        int size,
        String sortBy,
        Sort.Direction direction) {

        // Validate search fields and paginatio parameters
        validateFilters(request);
        validateFields(page, "page");
        validateFields(size, "size");

        if (sortBy == null || !ALLOWED_SORT_FIELDS.contains(sortBy)) { throw new InvalidProduct ("Invalid sorting field: " + sortBy); }

        // Biuld dinamic filtering conditions
        Specification<Product> spec = buildSpecification(request);

        // Combine sorting and pagination cirteria
        Sort sort = Sort.by(direction, sortBy).and(Sort.by("id")) ;
        Pageable pageable = PageRequest.of(page, size, sort);

        // Execute the filtered query and map the page content
        return repository.findAll(spec, pageable)
            .map(product -> new ProductResponse(
                mapper.toResponse(product),
                "Product found successfully!"
        ));
    }

    //* TRANSACCIONAL */
    @Transactional
    public ListProductResponse createProduct(List<ProductRequest> request) {
        if (request == null || request.isEmpty()) {
            throw new InvalidProduct("Product list cannot be empty");
        }

        List<ProductResponse> products = request.stream()
            .map(this::createProduct)
            .toList();
        
            return new ListProductResponse(products);
        
    }

    ////////////// PRIVATE METHODS //////////////
    
    private void validateFields(Object value, String field) {
        if (value == null) { throw new InvalidProduct(field + " is required!"); }

        switch (field) {
            case "name", "sku" -> { if (!(value instanceof String text) || text.isBlank()) { throw new InvalidProduct("Invalid " + field); } }
            case "category" -> { if (!(value instanceof Category)) { throw new InvalidProduct("Invalid category!"); } }
            case "price" -> { if (!(value instanceof BigDecimal price) || price.signum() < 0) { throw new InvalidProduct("Invalid price!"); } }
            case "stock" -> { if (!(value instanceof Integer stock) || stock < 0) { throw new InvalidProduct("Invalid stock!"); } }
            case "page" -> { if (!(value instanceof Integer page) || page < 0) { throw new InvalidProduct("Page cannot be negative!"); } }
            case "size" -> { if (!(value instanceof Integer size) || size < 1 || size > 100) { throw new InvalidProduct("Page size must be betwee 1 and 100!"); } }
            default -> throw new IllegalArgumentException("Unknown field: " + field);
        }    
    }

    private void validateRequest(ProductRequest request) {
        if (request == null) { throw new InvalidProduct("Request cannot be empty!"); }
        validateFields(request.name(), "name");
        validateFields(request.sku(), "sku");
        validateFields(request.category(), "category");
        validateFields(request.price(), "price");
        validateFields(request.stock(), "stock");

    }

    private Product getById(Long id) { return repository.findById(id).orElseThrow(() -> new ProductNotFound(id)); }

    private void validateFilters(ProductSearchRequest request) {
        if (request.category() != null) { validateFields(request.category(), "category"); }
        if (request.name    () != null) { validateFields(request.name    (), "name");     }
        if (request.minPrice() != null) { validateFields(request.minPrice(), "price");    }
        if (request.maxPrice() != null) { validateFields(request.maxPrice(), "price");    }
        if (request.minStock() != null) { validateFields(request.minStock(), "stock");    }
        if (request.maxStock() != null) { validateFields(request.maxStock(), "stock");    }

        // Ensure price range is valid
        if (request.minPrice() != null && request.maxPrice() != null && request.minPrice().compareTo(request.maxPrice()) > 0) { throw new InvalidProduct("Minimum price cannot exceed maximum price!"); }        
        if (request.minStock() != null && request.maxStock() != null && request.minStock() > request.maxStock())              { throw new InvalidProduct("Minimum stock cannto exceed maximum stock!"); }
    }

    private Specification<Product> buildSpecification(ProductSearchRequest request) {
        // Initialize the specifications without filtering conditions.
        Specification<Product> spec = (root, query, cb) -> cb.conjunction();

        // Add only the filtes provided by the user
        if (request.category() != null) { spec = spec.and(ProductSpecification.hasCategory (request.category())); }
        if (request.name    () != null) { spec = spec.and(ProductSpecification.containsName(request.name    ())); }
        if (request.minPrice() != null) { spec = spec.and(ProductSpecification.hasMinPrice (request.minPrice())); }
        if (request.maxPrice() != null) { spec = spec.and(ProductSpecification.hasMaxPrice (request.maxPrice())); }
        if (request.minStock() != null) { spec = spec.and(ProductSpecification.hasMinStock (request.minStock())); }
        if (request.maxStock() != null) { spec = spec.and(ProductSpecification.hasMaxStock (request.maxStock())); }

        return spec;
    }

}
