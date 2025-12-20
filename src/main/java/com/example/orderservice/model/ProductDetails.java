package com.example.orderservice.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Data
@Entity
@ToString
@Table(name = "product_details")
public class ProductDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "product_id", nullable = false)
    @JsonProperty("productId")
    private Long productId;

    @Column(name = "customer_id", nullable = false)
    @JsonProperty("customerId")
    private Long customerId;

    @Column(name = "customer_name", nullable = false)
    @JsonProperty("customerName")
    private String customerName;

    @Column(name = "product_name", nullable = false)
    @JsonProperty("productName")
    private String productName;

    @Column(name = "product_description")
    @JsonProperty("productDescription")
    private String productDescription;

    @Column(name = "product_price", nullable = false)
    @JsonProperty("productPrice")
    private Double productPrice;

    @Column(name = "product_quantity", nullable = false)
    @JsonProperty("productQuantity")
    private Integer productQuantity;

    @Column(name = "customer_address")
    @JsonProperty("customerAddress")
    private String customerAddress;

    @Column(name = "customer_phone")
    @JsonProperty("customerPhone")
    private String customerPhone;

    @Column(name = "customer_email")
    @JsonProperty("customerEmail")
    private String customerEmail;

    public ProductDetails() {}
}
