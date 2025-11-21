package com.evan.Lab_7;

import com.evan.Lab_7.product;
import com.evan.Lab_7.productservice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final productservice productservice = null;

    public ProductController(productservice productService) {
        this.productservice = productService;
    }

    // READ ALL Products - GET /api/products
    @GetMapping
    public ResponseEntity<List<product>> getAllProducts() {
        List<product> products = productservice.getAllProducts();
        return ResponseEntity.ok(products);
    }

    // READ ONE Product - GET /api/products/{id}
    @GetMapping("/{id}")
    public ResponseEntity<product> getProductById(@PathVariable Long id) {
        Optional<product> product = productservice.getProductById(id);

        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // CREATE a new Product - POST /api/products
    @PostMapping
    public ResponseEntity<product> createProduct(@RequestBody product product) {
        product createdProduct = productservice.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
    }

    // UPDATE an existing Product - PUT /api/products/{id}
    @PutMapping("/{id}")
    public ResponseEntity<product> updateProduct(@PathVariable Long id, @RequestBody product productDetails) {
        Optional<product> updatedProduct = productservice.updateProduct(id, productDetails);

        if (updatedProduct.isPresent()) {
            return ResponseEntity.ok(updatedProduct.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE a Product - DELETE /api/products/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        boolean deleted = productservice.deleteProduct(id);

        if (deleted) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}