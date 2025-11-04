//package com.example.reviewservices.repository;
//
//import com.example.reviewservices.model.Review;
//import org.springframework.data.jpa.repository.JpaRepository;
//import java.util.List;
//
//public interface ReviewRepository extends JpaRepository<Review, Integer> {
//    List<Review> findByProductId(int productId);
//}


package com.example.reviewservices.repository;

import com.example.reviewservices.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Integer> {
    List<Review> findByProductId(int productId);
}
