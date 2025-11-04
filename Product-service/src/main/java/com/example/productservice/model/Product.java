//package com.example.productservice.model;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.Id;
//import jakarta.validation.constraints.Max;
//import jakarta.validation.constraints.Min;
//
//@Entity
//public class Product {
//
//    @Id
//    private int id;
//    private String name;
//    private double price;
//
//    @Min(0)
//    @Max(100)
//    private double weight;
//
//    public Product() {}
//
//    public Product(int id, String name, double price, double weight) {
//        this.id = id;
//        this.name = name;
//        this.price = price;
//        this.weight = weight;
//    }
//
//
//}
package com.example.productservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Product {

    @Id
    private int productId;  // doit être unique, clé primaire

    private String name;
    private int weight;

    public Product() {}

    public Product(int productId, String name, int weight) {
        this.productId = productId;
        this.name = name;
        this.weight = weight;
    }

    // getters et setters
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getWeight() { return weight; }
    public void setWeight(int weight) { this.weight = weight; }
}
