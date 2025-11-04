package com.example.productcompositeservice.model;

import java.util.List;

public class Product {

    private int productId;
    private String name;
    private int weight;
    private List<Review> reviews;
    private List<Recommendation> recommendations;

    public Product(int productId, String name, int weight,
                            List<Review> reviews, List<Recommendation> recommendations) {
        this.productId = productId;
        this.name = name;
        this.weight = weight;
        this.reviews = reviews;
        this.recommendations = recommendations;
    }

    // getters et setters
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getWeight() { return weight; }
    public void setWeight(int weight) { this.weight = weight; }

    public List<Review> getReviews() { return reviews; }
    public void setReviews(List<Review> reviews) { this.reviews = reviews; }

    public List<Recommendation> getRecommendations() { return recommendations; }
    public void setRecommendations(List<Recommendation> recommendations) { this.recommendations = recommendations; }
}
