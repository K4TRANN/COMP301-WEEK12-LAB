package com.example.product.server;

import com.example.product.repository.ProductRepository;

/**
 * TODO: After defining product.proto and generating sources, extend the
 * generated ProductServiceGrpc.ProductServiceImplBase class.
 *
 * Implement the three RPC methods required by the lab handout:
 * - GetProduct: unary response; use NOT_FOUND for an unknown ID.
 * - GetAvailableProducts: return one response containing available products.
 * - StreamProducts: send available products individually to the observer.
 */
public class ProductServiceImpl {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    // TODO: Extend the generated service base class and override RPC methods.
}
