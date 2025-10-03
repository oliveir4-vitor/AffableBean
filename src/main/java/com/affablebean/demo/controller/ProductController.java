package com.affablebean.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.affablebean.demo.Service.ProductService;
import com.affablebean.demo.model.Product;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {
    
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<Void> save(@RequestBody Product product) {
        productService.save(product);

        return ResponseEntity.ok().build();
    }

    @GetMapping
    public List<Product> allProducts() {
        List<Product> products = productService.listAllProducts();

        return products;
    } 
}
