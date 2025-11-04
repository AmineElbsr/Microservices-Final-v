//package com.example.reviewservices.controller;
//
//import com.example.reviewservices.model.Review;
//import com.example.reviewservices.repository.ReviewRepository;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/reviews")
//public class ReviewController {
//
//    private final ReviewRepository repository;
//
//    public ReviewController(ReviewRepository repository) {
//        this.repository = repository;
//    }
//
//    @GetMapping
//    public List<Review> getAll() {
//        return repository.findAll();
//    }
//
//    @GetMapping("/{productId}")
//    public List<Review> getByProductId(@PathVariable int productId) {
//        return repository.findByProductId(productId);
//    }
//
//    @PostMapping
//    public Review create(@RequestBody Review review) {
//        return repository.save(review);
//    }
//}


package com.example.reviewservices.controller;

import com.example.reviewservices.model.Review;
import com.example.reviewservices.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    @Autowired
    private ReviewRepository reviewRepository;

    // GET : toutes les reviews pour un produit
    @GetMapping("/{productId}")
    public List<Review> getReviewsByProduct(@PathVariable int productId) {
        return reviewRepository.findByProductId(productId);
    }

    // POST : ajouter une review
    @PostMapping
    public Review addReview(@RequestBody Review review) {
        return reviewRepository.save(review);
    }

    // PUT : mettre à jour une review
    @PutMapping("/{id}")
    public Review updateReview(@PathVariable int id, @RequestBody Review updatedReview) {
        updatedReview.setReviewId(id);
        return reviewRepository.save(updatedReview);
    }

    // DELETE : supprimer une review
    @DeleteMapping("/{id}")
    public void deleteReview(@PathVariable int id) {
        reviewRepository.deleteById(id);
    }
}
