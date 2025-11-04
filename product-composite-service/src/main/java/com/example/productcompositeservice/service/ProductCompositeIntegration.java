package com.example.productcompositeservice.service;

import com.example.productcompositeservice.model.Product;
import com.example.productcompositeservice.model.Review;
import com.example.productcompositeservice.model.Recommendation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

@Service
public class ProductCompositeIntegration {

    @Autowired
    private RestTemplate restTemplate;

    public Product getProduct(int productId) {
        return restTemplate.getForObject("http://localhost:8081/product/" + productId, Product.class);
    }

    public List<Review> getReviews(int productId) {
        Review[] reviews = restTemplate.getForObject("http://localhost:8082/review?productId=" + productId, Review[].class);
        return reviews != null ? List.of(reviews) : Collections.emptyList();
    }

    public List<Recommendation> getRecommendations(int productId) {
        Recommendation[] recs = restTemplate.getForObject("http://localhost:8083/recommendation?productId=" + productId, Recommendation[].class);
        return recs != null ? List.of(recs) : Collections.emptyList();
    }
}
