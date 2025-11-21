package com.evan.Lab_7;

import com.evan.Lab_7.product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class productservice {

    private final List<product> products = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(3);

    public productservice() {
        // Initialize with mock data
        products.add(new product(1L, "Laptop Pro", 1299.99));
        products.add(new product(2L, "Wireless Mouse", 29.99));
        products.add(new product(3L, "Mechanical Keyboard", 89.99));
    }

    public List<product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public Optional<product> getProductById(Long id) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst();
    }

    public product createProduct(product product) {
        Long newId = idCounter.incrementAndGet();
        product.setId(newId);
        products.add(product);
        return product;
    }

    public Optional<product> updateProduct(Long id, product productDetails) {
        Optional<product> existingProduct = getProductById(id);

        if (existingProduct.isPresent()) {
            product product = existingProduct.get();
            product.setName(productDetails.getName());
            product.setPrice(productDetails.getPrice());
            return Optional.of(product);
        }

        return Optional.empty();
    }

    public boolean deleteProduct(Long id) {
        return products.removeIf(product -> product.getId().equals(id));
    }
}