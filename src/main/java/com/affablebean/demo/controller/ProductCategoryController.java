package com.affablebean.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.affablebean.demo.Service.ProductcategoryService;
import com.affablebean.demo.model.ProductCategory;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/product-category")
@RequiredArgsConstructor
public class ProductCategoryController {
    
    private final ProductcategoryService productcategoryService;

    @PostMapping
    public ResponseEntity<Void> save(@RequestBody ProductCategory productCategory) {
        productcategoryService.save(productCategory);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public List<ProductCategory> listAllProductCategory() {
        List<ProductCategory> productCategory = productcategoryService.allProductCategories();
        return productCategory;
    }
}
