package com.shopeasy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;

@SpringBootApplication
@RestController
@RequestMapping("/api")
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @GetMapping("/products")
    public ResponseEntity<Map<String, Object>> getProducts() {
        List<Map<String, Object>> products = new ArrayList<>();

        Map<String, Object> p1 = new LinkedHashMap<>();
        p1.put("id", 1);
        p1.put("name", "Laptop");
        p1.put("price", 999.99);
        p1.put("category", "Electronics");
        products.add(p1);

        Map<String, Object> p2 = new LinkedHashMap<>();
        p2.put("id", 2);
        p2.put("name", "T-Shirt");
        p2.put("price", 29.99);
        p2.put("category", "Clothing");
        products.add(p2);

        Map<String, Object> p3 = new LinkedHashMap<>();
        p3.put("id", 3);
        p3.put("name", "Coffee Mug");
        p3.put("price", 12.50);
        p3.put("category", "Kitchen");
        products.add(p3);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("success", true);
        response.put("total", products.size());
        response.put("data", products);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", "UP");
        response.put("service", "ShopEasy API");
        response.put("version", "1.0.0");
        return ResponseEntity.ok(response);
    }
}