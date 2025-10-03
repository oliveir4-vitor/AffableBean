package com.affablebean.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.affablebean.demo.model.ProductCategory;
import com.affablebean.demo.repository.ProductCategoryRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class ProductcategoryService {
    
    private final ProductCategoryRepository productCategoryRepository;

    public void save(ProductCategory productCategory) {
        productCategoryRepository.saveAndFlush(productCategory);
    }

    public List<ProductCategory> allProductCategories() {
        List<ProductCategory> productCategories = productCategoryRepository.findAll();
        return productCategories;
    }
}
