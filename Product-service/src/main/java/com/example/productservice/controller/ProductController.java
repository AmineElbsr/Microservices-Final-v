package com.example.productservice.controller;

import com.example.productservice.model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    // Simuler une base de données avec une Map
    private static final Map<Integer, Product> productDB = new HashMap<>();

    static {
        productDB.put(1, new Product(1, "Laptop", 1500));
        productDB.put(2, new Product(2, "Smartphone", 200));
        productDB.put(3, new Product(3, "Tablet", 500));
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable int id) {
        Product p = productDB.get(id);
        if (p == null) {
            throw new IllegalArgumentException("Produit non trouvé pour ID: " + id);
        }
        return p;
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable int id, @RequestBody Product updatedProduct) {
        updatedProduct.setProductId(id);
        productDB.put(id, updatedProduct);
        return updatedProduct;
    }
}
