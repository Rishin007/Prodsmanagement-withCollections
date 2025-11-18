package com.example.service;

import com.example.entity.Product;

import java.util.List;

public interface ProductService {

    Product addProduct(Product product);
    List<Product> findAllProducts();
    Product findProductById(int id);
    Product updateProduct(int id,Product product);
    String deleteProduct(int id);

    // Custom serach operations using Stream API

    List<Product> searchByName(String name);
    List<Product> searchByCategory(String category);
    List<Product> searchByPriceRange(double min, double max);
}
