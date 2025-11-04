//package com.example.reviewservices.model;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.Id;
//
//@Entity
//public class Review {
//
//    @Id
//    @GeneratedValue
//    private int id;
//    private int productId;
//    private String author;
//    private String content;
//    private String Subject;
//
//    // 🔹 Constructeur vide obligatoire
//    public Review() {}
//
//    // 🔹 Constructeur avec arguments
//    public Review(int productId, String author, String content , String Subject) {
//        this.productId = productId;
//        this.author = author;
//        this.content = content;
//        this.Subject = Subject;
//    }
//
//    // 🔹 Getters (obligatoires pour l'affichage JSON)
//    public int getId() {
//        return id;
//    }
//
//    public int getProductId() {
//        return productId;
//    }
//
//    public String getAuthor() {
//        return author;
//    }
//    public String getSubject() {
//        return Subject;
//    }
//
//    public String getContent() {
//        return content;
//    }
//
//    // 🔹 Setters (obligatoires pour la désérialisation JSON)
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public void setProductId(int productId) {
//        this.productId = productId;
//    }
//
//    public void setAuthor(String author) {
//        this.author = author;
//    }
//
//    public void setContent(String content) {
//        this.content = content;
//    }
//    public void setSubject(String subject) {
//        this.Subject = subject;
//    }
//
//}

package com.example.reviewservices.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int reviewId;

    private int productId;
    private String author;
    private String subject;
    private String content;

    public Review() {}

    public Review(int productId, String author, String subject, String content) {
        this.productId = productId;
        this.author = author;
        this.subject = subject;
        this.content = content;
    }

    // getters et setters
    public int getReviewId() { return reviewId; }
    public void setReviewId(int reviewId) { this.reviewId = reviewId; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
