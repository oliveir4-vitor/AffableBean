package com.affablebean.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.affablebean.demo.model.Product;
import com.affablebean.demo.repository.ProductRepository;


@Service
public class ProductService {
    
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void save(Product product) {
        productRepository.saveAndFlush(product);
    }

    public List<Product> listAllProducts() {
        List<Product> products = productRepository.findAll();

        return products;
    }
}
