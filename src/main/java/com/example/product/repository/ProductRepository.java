package com.example.product.repository;

import java.util.List;
import java.util.Optional;

/**
 * TODO: Implement an in-memory repository containing at least seven products.
 * Include several categories and both available and unavailable products.
 *
 * After completing product.proto, import the generated Product message and
 * implement the methods below.
 */
public class ProductRepository {

    // TODO: Store products in an appropriate collection.

    public Optional<com.example.product.Product> findById(int productId) {
        // TODO: Find and return a product by its ID.
        throw new UnsupportedOperationException("TODO: implement findById");
    }

    public List<com.example.product.Product> findAll() {
        // TODO: Return all products.
        throw new UnsupportedOperationException("TODO: implement findAll");
    }

    public List<com.example.product.Product> findAvailable() {
        // TODO: Return only products whose available field is true.
        throw new UnsupportedOperationException("TODO: implement findAvailable");
    }
}
