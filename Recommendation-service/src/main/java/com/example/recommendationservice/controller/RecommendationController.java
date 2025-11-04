//package com.example.recommendationservice.controller;
//
//import com.example.recommendationservice.model.Recommendation;
//import com.example.recommendationservice.service.RecommendationService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/recommendations")
//public class RecommendationController {
//
//    private final RecommendationService service;
//
//    public RecommendationController(RecommendationService service) {
//        this.service = service;
//    }
//
//    @GetMapping("/product/{productId}")
//    public List<Recommendation> getRecommendations(@PathVariable Long productId) {
//        return service.getByProductId(productId);
//    }
//
//    @PostMapping
//    public Recommendation create(@RequestBody Recommendation recommendation) {
//        return service.save(recommendation);
//    }
//}

package com.example.recommendationservice.controller;

import com.example.recommendationservice.model.Recommendation;
import com.example.recommendationservice.repository.RecommendationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {

    @Autowired
    private RecommendationRepository repository;

    @GetMapping("/{productId}")
    public List<Recommendation> getRecommendationsByProduct(@PathVariable int productId) {
        return repository.findByProductId(productId);
    }

    @PostMapping
    public Recommendation addRecommendation(@RequestBody Recommendation recommendation) {
        return repository.save(recommendation);
    }

    @PutMapping("/{id}")
    public Recommendation updateRecommendation(@PathVariable int id, @RequestBody Recommendation updated) {
        updated.setRecommendationId(id);
        return repository.save(updated);
    }

    @DeleteMapping("/{id}")
    public void deleteRecommendation(@PathVariable int id) {
        repository.deleteById(id);
    }
}
