package com.example.productcompositeservice.api;

import com.example.productcompositeservice.model.Recommendation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "recommendation-service")
public interface RecommandationClient {
    @GetMapping("/recommendations/{productId}")
    List<Recommendation> getRecommendations(@PathVariable int productId);
}
