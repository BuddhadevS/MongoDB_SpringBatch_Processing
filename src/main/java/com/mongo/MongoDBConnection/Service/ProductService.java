package com.mongo.MongoDBConnection.Service;


import com.mongo.MongoDBConnection.Model.Product;
import com.mongo.MongoDBConnection.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Save a single product
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // Save multiple products
    public List<Product> saveAllProducts(List<Product> products) {
        return productRepository.saveAll(products);
    }

    // Find product by ID
    public Optional<Product> getProductById(String id) {
        return productRepository.findById(id);
    }

    // Find all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Delete product by ID
    public void deleteProductById(String id) {
        productRepository.deleteById(id);
    }

    // Delete all products
    public void deleteAllProducts() {
        productRepository.deleteAll();
    }
}

