package com.example.sr_c1_e1.repositories;

import com.example.sr_c1_e1.model.Product;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

/**
 * ProductRepository - Data Access Layer Interface
 * 
 * WHY this interface exists:
 * - Provides abstraction between business logic and data persistence
 * - Follows Spring Data Repository pattern for clean separation of concerns
 * - Enables easy mocking and testing of data access operations
 * - Allows Spring to auto-generate implementation at runtime
 * 
 * WHEN to use this repository:
 * - When you need to perform CRUD operations on Product entities
 * - In service classes that handle business logic for products
 * - When implementing reactive/non-blocking database operations
 * - For operations like: save(), findById(), findAll(), delete(), etc.
 * 
 * REACTIVE APPROACH:
 * - Extends ReactiveCrudRepository for non-blocking I/O operations
 * - Returns Mono<Product> for single results and Flux<Product> for multiple
 * results
 * - Ideal for high-throughput applications that need to handle many concurrent
 * requests
 * - Works well with reactive databases like MongoDB, R2DBC-supported databases
 */
public interface ProductRepository extends ReactiveCrudRepository<Product, Integer> {
    // Spring Data automatically provides implementations for:
    // - Mono<Product> save(Product product) - Create or update a product
    // - Mono<Product> findById(Integer id) - Find product by ID
    // - Flux<Product> findAll() - Get all products
    // - Mono<Void> deleteById(Integer id) - Delete product by ID
    // - Mono<Boolean> existsById(Integer id) - Check if product exists

    // Custom query methods can be added here when needed:
    // Example: Flux<Product> findByNameContaining(String name);
    // Example: Flux<Product> findByPriceBetween(Double minPrice, Double maxPrice);
}
