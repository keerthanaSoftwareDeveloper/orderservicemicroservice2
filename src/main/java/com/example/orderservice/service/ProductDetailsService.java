package com.example.orderservice.service;

import com.example.orderservice.model.ProductDetails;
import com.example.orderservice.repository.ProductRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductDetailsService {

    private final ProductRepository repository;

    public ProductDetailsService(ProductRepository repository) {
        this.repository = repository;
    }
@CircuitBreaker(name = "orderService",fallbackMethod = "saveProductFallBack")
    public ProductDetails saveProduct(ProductDetails product) {
        return repository.save(product);
    }

    public ProductDetails saveProductFallBack(ProductDetails product) {
        return repository.save(product);
    }

    public List<ProductDetails> getAllProducts() {
        return repository.findAll();
    }
}
