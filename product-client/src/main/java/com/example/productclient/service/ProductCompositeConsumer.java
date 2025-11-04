package com.example.productclient.service;

import com.example.productclient.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ProductCompositeConsumer {

    @Autowired
    private RestTemplate restTemplate;

    private final String baseUrl = "http://localhost:8084/product-composite";

    // GET
    public Product getProduct(int id) {
        return restTemplate.getForObject(baseUrl + "/" + id, Product.class);
    }

    // POST
    public Product createProduct(Product product) {
        return restTemplate.postForObject(baseUrl + "/", product, Product.class);
    }

    // PUT
    public void updateProduct(int id, Product product) {
        restTemplate.put(baseUrl + "/" + id, product);
    }
}
