package com.example.productcompositeservice.model;



public class Recommendation {
    private int rid;
    private int productId;
    private String author;
    private String content;

    public Recommendation() {}

    public Recommendation(int rid, int productId, String author, String content) {
        this.rid = rid;
        this.productId = productId;
        this.author = author;
        this.content = content;
    }

    public Recommendation(int i, int productId, String essayezLeProduitX) {
    }

    public int getRecommendationId() { return rid; }
    public void setRecommendationId(int recommendationId) { this.rid = rid; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
