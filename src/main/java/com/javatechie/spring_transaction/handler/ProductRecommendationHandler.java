package com.javatechie.spring_transaction.handler;

import com.javatechie.spring_transaction.entity.Product;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductRecommendationHandler {
    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public List<Product> getRecommendations() {
        // simulate hardcoded product recommendations
        List<Product> recommendations = new ArrayList<>();

        recommendations.add(new Product(101, "Wireless Headphones", 99.99, 50));
        recommendations.add(new Product(102, "Smartphone Case", 19.99, 200));
        recommendations.add(new Product(103, "Bluetooth Speaker", 49.99, 75));
        recommendations.add(new Product(104, "Gaming Mouse", 59.99, 100));

        System.out.println("Recommendations fetched for customer ");
        return recommendations;

    }
}
