package com.example.service.impl;

import com.example.entity.Product;
import com.example.exception.ProductNotFoundException;
import com.example.service.ProductService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {
    private static List<Product> productList=new ArrayList<>();

    @PostConstruct
    public void init()
    {
        productList.add(new Product(1, "Laptop", 55000, "Electronics"));
        productList.add(new Product(2, "Mobile", 30000, "Electronics"));
        productList.add(new Product(3, "Shirt", 1500, "Fashion"));
        IO.println("----------ready to test all-------------");
    }
    @Override
    public Product addProduct(Product product) {
        productList.add(product);
        return product;
    }

    @Override
    public List<Product> findAllProducts() {
        return productList;
    }

    @Override
    public Product findProductById(int id) {
        return productList.stream()
                .filter(product -> product.getId()==id)
                .findFirst()
                .orElseThrow(()->new ProductNotFoundException("Product with id "+id+" not found"));
    }

    @Override
    public Product updateProduct(int id, Product product) {
        Product existing = findProductById(id);
        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setCategory(product.getCategory());
        productList.set(productList.indexOf(existing),existing);
        return existing;
    }

    @Override
    public String deleteProduct(int id) {
        Product p = findProductById(id);
        productList.remove(p);
        return "Product deleted successfully!";
    }

    @Override
    public List<Product> searchByName(String name) {
        return productList.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());

    }

    @Override
    public List<Product> searchByCategory(String category) {
        return productList.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());

    }

    @Override
    public List<Product> searchByPriceRange(double min, double max) {
        return productList.stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .collect(Collectors.toList());

    }
}
