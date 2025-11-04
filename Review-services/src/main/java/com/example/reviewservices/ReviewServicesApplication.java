//package com.example.reviewservices;
//
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//
//@SpringBootApplication
//public class ReviewServicesApplication {
//
//    public static void main(String[] args) {
//        SpringApplication.run(ReviewServicesApplication.class, args);
//    }
//
//}
package com.example.reviewservices;

import com.example.reviewservices.model.Review;
import com.example.reviewservices.repository.ReviewRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
public class ReviewServicesApplication {
    public static void main(String[] args) {
        SpringApplication.run(ReviewServicesApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(ReviewRepository reviewRepository) {
        return args -> {
            reviewRepository.save(new Review(1, "Alice", "Excellent", "Très bon produit"));
            reviewRepository.save(new Review(1, "Bob", "Moyen", "Satisfaisant"));
            reviewRepository.save(new Review(2, "Charlie", "Super", "Je recommande"));
        };
    }
}

