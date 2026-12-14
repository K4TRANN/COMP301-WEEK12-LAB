package com.example.product.repository;

import com.example.product.Product;

import java.util.*;
import java.util.stream.Collectors;

/**
 * TODO: Implement an in-memory repository containing at least seven products.
 * Include several categories and both available and unavailable products.
 *
 * After completing product.proto, import the generated Product message and
 * implement the methods below.
 */
public class ProductRepository {
    private final Map<Integer, Product> products = new LinkedHashMap<>();

    // TODO: Store products in an appropriate collection.
    public ProductRepository(){
        addProduct(101, "8BitDo Ultimate 2C", "Best gamepad", 1999.99, true, "Gaming", 5.0f);
        addProduct(102, "Sony Dualsense", "Worst gamepad", 5000.00, true, "Gaming", 3.8f);
        addProduct(103, "XBOX Gamepad", "Mediocre gamepad", 3029.00, false, "Gaming", 4.7f);
        addProduct(104, "Mein Kampf", "Humanity lessons", 42.00, true, "Books", 4.5f);
        addProduct(105, "Television", "television it is", 50.50, false, "Electronics", 4.0f);
    }

        private void addProduct(int id, String name, String description, double price, boolean available, String cat, float rating){
            Product product = Product.newBuilder()
                    .setProductId(id)
                    .setName(name)
                    .setDescription(description)
                    .setPrice(price)
                    .setAvailable(available)
                    .setCategory(cat)
                    .setRating(rating)
                    .build();
            products.put(id,product);
        }


    public Optional<com.example.product.Product> findById(int productId) {
        // TODO: Find and return a product by its ID.
        return Optional.ofNullable(products.get(productId));
    }

    public List<com.example.product.Product> findAll() {
        // TODO: Return all products.
        return new ArrayList<>(products.values());
    }

    public List<com.example.product.Product> findAvailable() {
        // TODO: Return only products whose available field is true.
        return products.values().stream()
                .filter(Product::getAvailable)
                .collect(Collectors.toList());
    }
}
