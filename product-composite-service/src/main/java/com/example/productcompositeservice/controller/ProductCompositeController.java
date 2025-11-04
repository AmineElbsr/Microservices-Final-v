package com.example.productcompositeservice.controller;

import com.example.productcompositeservice.api.ProductClient;
import com.example.productcompositeservice.api.ReviewClient;
import com.example.productcompositeservice.api.RecommandationClient;
import com.example.productcompositeservice.model.Product;
import com.example.productcompositeservice.model.Product;
import com.example.productcompositeservice.model.Review;
import com.example.productcompositeservice.model.Recommendation;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product-composite")
public class ProductCompositeController {

    @Autowired
    private ProductClient productClient;

    @Autowired
    private ReviewClient reviewClient;

    @Autowired
    private RecommandationClient recommendationClient;

    private final Counter getCounter;
    private final Counter postPutCounter;

    @Autowired
    public ProductCompositeController(MeterRegistry registry) {
        this.getCounter = Counter.builder("requests.get.count")
                .description("Nombre de requêtes GET reçues")
                .register(registry);

        this.postPutCounter = Counter.builder("requests.postput.count")
                .description("Nombre de requêtes POST et PUT reçues")
                .register(registry);
    }

    @GetMapping("/{id}")
    @CircuitBreaker(name = "productCompositeCB", fallbackMethod = "fallbackGetProductComposite")
    public Product getProductComposite(@PathVariable int id) {
        getCounter.increment();  // compteur GET
        Product p = productClient.getProduct(id);
        List<Review> r = reviewClient.getReviews(id);
        List<Recommendation> rec = recommendationClient.getRecommendations(id);
        return new Product(p.getProductId(), p.getName(), p.getWeight(), r, rec);
    }

    @PostMapping("/")
    public Product createProductComposite(@RequestBody Product product) {
        postPutCounter.increment(); // compteur POST
        return product; // ou logique de création réelle
    }

    @PutMapping("/{id}")
    public Product updateProductComposite(@PathVariable int id, @RequestBody Product product) {
        postPutCounter.increment(); // compteur PUT
        product.setProductId(id);
        return product; // ou logique de mise à jour réelle
    }

    public Product fallbackGetProductComposite(int id, Throwable ex) {
        System.out.println("Fallback triggered due to: " + ex.getMessage());
        return new Product(id, "Fallback Product", 0, Collections.emptyList(), Collections.emptyList());
    }
}

//@RestController
//@RequestMapping("/product-composite")
//public class ProductCompositeController {
//
//    @Autowired
//    private ProductClient productClient;
//
//    @Autowired
//    private ReviewClient reviewClient;
//
//    @Autowired
//    private RecommandationClient recommendationClient;
//
//    @GetMapping("/{id}")
//    @io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker(
//            name = "productCompositeCB",
//            fallbackMethod = "fallbackGetProductComposite"
//    )
//    public Product getProductComposite(@PathVariable int id) {
//        Product p = productClient.getProduct(id);
//        List<Review> r = reviewClient.getReviews(id);
//        List<Recommendation> rec = recommendationClient.getRecommendations(id);
//        return new Product(p.getProductId(), p.getName(), p.getWeight(), r, rec);
//    }
//
//    public Product fallbackGetProductComposite(int id, Throwable ex) {
//        System.out.println("Fallback triggered due to: " + ex.getMessage());
//        return new Product(id, "Fallback Product", 0, Collections.emptyList(), Collections.emptyList());
//    }
//}



//package com.example.productcompositeservice.controller;
//
//import com.example.productcompositeservice.model.Product;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/product-composite")
//public class ProductCompositeController{
//
//    @GetMapping("/{id}")
//    public Product getProduct(@PathVariable String id) {
//
//        // Nettoyer le PathVariable pour éviter les retours à la ligne ou espaces
//        id = id.trim();
//
//        int productId;
//        try {
//            productId = Integer.parseInt(id);
//        } catch (NumberFormatException e) {
//            throw new IllegalArgumentException("ID du produit invalide : " + id);
//        }
//
//        // Simuler la récupération du produit (exemple)
//        return new Product(productId, "Sample Product " + productId,100);
//    }
//}







//import com.example.productcompositeservice.model.ProductComposite;
//package com.example.productcompositeservice.controller;
//
//
//import com.example.productcompositeservice.model.Product;
//import com.example.productcompositeservice.model.Review;
//import com.example.productcompositeservice.model.Recommendation;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.Arrays;
//import java.util.List;
//
//@RestController
//@RequestMapping("/product-composite")
//public class ProductCompositeController {
//
//    @GetMapping("/{id}")
//    public Product getProduct(@PathVariable String id) {
//
//        // Nettoyer le PathVariable pour éviter les retours à la ligne ou espaces
//        id = id.trim();
//
//        int productId;
//        try {
//            productId = Integer.parseInt(id);
//        } catch (NumberFormatException e) {
//            throw new IllegalArgumentException("ID du produit invalide : " + id);
//        }
//
//        // Simuler les avis
//        List<Review> reviews = Arrays.asList(
//                new Review(101, productId, "Alice", "Excellent", "Très bon produit"),
//                new Review(102, productId, "Bob", "Moyen", "Satisfaisant")
//        );
//
//        // Simuler les recommandations
//        List<Recommendation> recommendations = Arrays.asList(
//                new Recommendation(201, productId, "System", "Essayez le produit X"),
//                new Recommendation(202, productId, "System", "Voir aussi le produit Y")
//        );
//
//        // Retourner l'objet composite avec toutes les informations
//        return new Product(
//                productId,
//                "Sample Product " + productId,
//                100,
//                reviews,
//                recommendations
//        );
//    }
//    @PutMapping("/{id}")
//    public Product updateProductComposite(@PathVariable String id,
//                                                   @RequestBody Product updatedProduct) {
//
//        // Nettoyer et convertir l'ID
//        id = id.trim();
//        int productId;
//        try {
//            productId = Integer.parseInt(id);
//        } catch (NumberFormatException e) {
//            throw new IllegalArgumentException("ID du produit invalide : " + id);
//        }
//
//        // Ici, on simule la mise à jour en renvoyant le produit mis à jour
//        updatedProduct.setProductId(productId);
//        return updatedProduct;
//    }
//}


//
//@RestController
//@RequestMapping("/product-composite")
//public class ProductCompositeController {
//
//    @Autowired
//    private ProductClient productClient;
//
//    @Autowired
//    private ReviewClient reviewClient;
//
//    @Autowired
//    private RecommandationClient recommendationClient;
//
//    @GetMapping("/{id}")
//    @CircuitBreaker(name = "productCompositeCB", fallbackMethod = "fallbackGetProductComposite")
//    public Product getProductComposite(@PathVariable int id) {
//        Product product = productClient.getProduct(id);                     // appel product-service
//        List<Review> reviews = reviewClient.getReviews(id);                 // appel review-service
//        List<Recommendation> recommendations = recommendationClient.getRecommendations(id); // appel recommendation-service
//
//        return new Product(
//                product.getProductId(),
//                product.getName(),
//                product.getWeight(),
//                reviews,
//                recommendations
//        );
//    }
//
//    // Fallback si un service tombe
//    public Product fallbackGetProductComposite(int id, Throwable ex) {
//        return new Product(
//                id,
//                "Fallback Product",
//                0,
//                Collections.emptyList(),
//                Collections.emptyList()
//        );
//    }
//}

