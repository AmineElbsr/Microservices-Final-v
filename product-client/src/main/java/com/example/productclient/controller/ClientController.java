package com.example.productclient.controller;

import com.example.productclient.model.Product;
import com.example.productclient.service.ProductCompositeConsumer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/client")
public class ClientController {

    @Autowired
    private ProductCompositeConsumer consumer;

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable int id) {
        return consumer.getProduct(id);
    }

    @PostMapping("/")
    public Product createProduct(@RequestBody Product product) {
        return consumer.createProduct(product);
    }

    @PutMapping("/{id}")
    public void updateProduct(@PathVariable int id, @RequestBody Product product) {
        consumer.updateProduct(id, product);
    }
}
