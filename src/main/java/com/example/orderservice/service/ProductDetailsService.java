package com.example.orderservice.service;

import com.example.orderservice.common.APIResponse;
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

    @CircuitBreaker(name = "orderService", fallbackMethod = "saveProductFallBack")
    public APIResponse<ProductDetails> saveProduct(ProductDetails request) {
        ProductDetails savedProduct = repository.save(request);

        APIResponse<ProductDetails> response = new APIResponse<>();
        response.setStatus(200);
        response.setMessage("ORDER PLACED SUCCESSFULLY");
        response.setData(savedProduct);

        return response;
    }



    public APIResponse<ProductDetails> saveProductFallBack(
            ProductDetails request,
            Throwable ex) {

        APIResponse<ProductDetails> response = new APIResponse<>();
        response.setStatus(503);
        response.setMessage("ORDER SERVICE IS TEMPORARILY UNAVAILABLE");
        response.setData(null);

        return response;
    }

    public List<ProductDetails> getAllProducts() {
        return repository.findAll();
    }
}
