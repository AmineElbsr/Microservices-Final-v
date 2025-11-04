package com.example.recommendationservice;

import com.example.recommendationservice.model.Recommendation;
import com.example.recommendationservice.repository.RecommendationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
public class RecommendationServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(RecommendationServiceApplication.class, args);
    }

    // Seed data pour tests
    @Bean
    CommandLineRunner initDatabase(RecommendationRepository repo) {
        return args -> {
            repo.save(new Recommendation(1, "System", "Essayez le produit X"));
            repo.save(new Recommendation(1, "System", "Voir aussi le produit Y"));
            repo.save(new Recommendation(2, "System", "Produit recommandé Z"));
            repo.save(new Recommendation(3, "System", "Produit recommandé A"));
        };
    }
}
