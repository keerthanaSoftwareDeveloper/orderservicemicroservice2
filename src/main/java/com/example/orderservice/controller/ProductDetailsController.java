package com.example.orderservice.controller;

import com.example.orderservice.common.APIResponse;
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
    public APIResponse<ProductDetails> saveProduct(@RequestBody ProductDetails request) {

        try {
            return service.saveProduct(request);
        } catch (Exception e) {
            APIResponse<ProductDetails> apiResponse = new APIResponse<>();
            apiResponse.setStatus(500);
            apiResponse.setMessage("Internal Server Error");
            apiResponse.setData(null);
            return apiResponse;
        }
    }


    @GetMapping("/all")
    public ResponseEntity<List<ProductDetails>> getAllProducts() {
        return ResponseEntity.ok(service.getAllProducts());
    }
}
