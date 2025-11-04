package com.example.productcompositeservice.api;

import com.example.productcompositeservice.model.Review;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "review-service")
public interface ReviewClient {
    @GetMapping("/reviews/{productId}")
    List<Review> getReviews(@PathVariable int productId);
}
