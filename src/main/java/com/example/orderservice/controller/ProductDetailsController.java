package com.example.orderservice.controller;

import com.example.orderservice.model.ProductDetails;
import com.example.orderservice.service.ProductDetailsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductDetailsController {

    private final ProductDetailsService service;

    public ProductDetailsController(ProductDetailsService service) {
        this.service = service;
    }

    @PostMapping("/save")
    public ResponseEntity<ProductDetails> saveProduct(@RequestBody ProductDetails request) {

        ProductDetails saved = service.saveProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/all")
    public ResponseEntity<List<ProductDetails>> getAllProducts() {
        return ResponseEntity.ok(service.getAllProducts());
    }
}
