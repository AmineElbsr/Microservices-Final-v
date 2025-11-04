//package com.example.recommendationservice.service;
//
//import com.example.recommendationservice.model.Recommendation;
//import com.example.recommendationservice.repository.RecommendationRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class RecommendationService {
//
//    private final RecommendationRepository repository;
//
//    public RecommendationService(RecommendationRepository repository) {
//        this.repository = repository;
//    }
//
//    public List<Recommendation> getByProductId(Long productId) {
//        return repository.findByProductId(productId);
//    }
//
//    public Recommendation save(Recommendation recommendation) {
//        return repository.save(recommendation);
//    }
//}
