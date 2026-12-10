/*
 * Exercise 55 - Advanced Product Inventory Management
 * Purpose: Provide persistence and query operations for products.
 * URLs: None.
 */

package com.angel.springbootlearning.persistence4.ex55.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.angel.springbootlearning.persistence4.ex55.dto.InventoryStatisticsResponse;
import com.angel.springbootlearning.persistence4.ex55.models.Category;
import com.angel.springbootlearning.persistence4.ex55.models.Product;


public interface ProductRepository extends
    JpaRepository<Product, Long>,
    JpaSpecificationExecutor<Product> {
    // Retrieve products whose stock is below the specified threshold.
    @Query("SELECT p FROM product55 p WHERE p.stock < :threshold")
    List<Product> findLowStockProducts(@Param("threshold") Integer threshold);

    @Query("SELECT COALESCE(SUM(p.price * p.stock), 0) FROM product55 p")
    BigDecimal calculateTotalInventoryValue();

    @Query("SELECT COALESCE(SUM(p.price * p.stock), 0) FROM product55 p WHERE p.category = :category")
    BigDecimal calculateInventoryValueByCategory(@Param("category") Category category);

    @Query("SELECT p FROM product55 p WHERE p.price > (SELECT AVG(p2.price) FROM product55 p2)")
    List<Product> findProductsAboveAveragePrice();

    @Query("""
            SELECT NEW com.angel.springbootlearning.persistence4.ex55.dto.InventoryStatisticsResponse(
                p.category,
                COUNT(p),
                SUM(p.stock),
                SUM(p.price * p.stock)
            )
            FROM product55 p
            GROUP BY p.category
            """)
    List<InventoryStatisticsResponse> getInventoryStatisticsByCategory();
    
    // Filter categories by their aggregated stock.
    @Query("""
            SELECT NEW com.angel.springbootlearning.persistence4.ex55.dto.InventoryStatisticsResponse(
                p.category,
                COUNT(p),
                SUM(p.stock),
                SUM(p.price * p.stock)
            )
            FROM product55 p
            GROUP BY p.category
            HAVING SUM(p.stock) < :minimumStock
            """)
    List<InventoryStatisticsResponse> findCategoriesBelowMinimumStock(
        @Param("minimumStock") Integer minimumStock
    );            

    boolean existsBySkuIgnoreCase(String sku);

    boolean existsBySkuIgnoreCaseAndIdNot(String sku, Long id);
}
