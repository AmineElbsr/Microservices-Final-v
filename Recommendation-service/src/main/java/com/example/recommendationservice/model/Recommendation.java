//package com.example.recommendationservice.model;
//
//import jakarta.persistence.*;
//import jakarta.validation.constraints.Max;
//import jakarta.validation.constraints.Min;
//
//@Entity
//public class Recommendation {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long Rid;
//
//    private Long productId;
//    private String author;
//    private String content;
//
//    @Min(0)
//    @Max(100)
//    private int rate; // pourcentage de satisfaction
//
//    // Constructeur sans arguments
//    public Recommendation() {
//    }
//
//    // Constructeur avec tous les champs
//    public Recommendation(Long Rid, Long productId, String author, String content, int rate) {
//        this.Rid = Rid;
//        this.productId = productId;
//        this.author = author;
//        this.content = content;
//        this.rate = rate;
//    }
//
//    // Getters et Setters
//    public Long getRId() {
//        return Rid;
//    }
//
//    public void setRId(Long id) {
//        this.Rid = id;
//    }
//
//    public Long getProductId() {
//        return productId;
//    }
//
//    public void setProductId(Long productId) {
//        this.productId = productId;
//    }
//
//    public String getAuthor() {
//        return author;
//    }
//
//    public void setAuthor(String author) {
//        this.author = author;
//    }
//
//    public String getContent() {
//        return content;
//    }
//
//    public void setContent(String content) {
//        this.content = content;
//    }
//
//    public int getRate() {
//        return rate;
//    }
//
//    public void setRate(int rate) {
//        this.rate = rate;
//    }
//
//    // toString() pour affichage
//    @Override
//    public String toString() {
//        return "Recommendation{" +
//                "id=" + Rid +
//                ", productId=" + productId +
//                ", author='" + author + '\'' +
//                ", content='" + content + '\'' +
//                ", rate=" + rate +
//                '}';
//    }
//}


package com.example.recommendationservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Recommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int recommendationId;

    private int productId;
    private String author;
    private String content;

    public Recommendation() {}

    public Recommendation(int productId, String author, String content) {
        this.productId = productId;
        this.author = author;
        this.content = content;
    }

    // getters et setters
    public int getRecommendationId() { return recommendationId; }
    public void setRecommendationId(int recommendationId) { this.recommendationId = recommendationId; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
