package com.example.service.impl;

import com.example.entity.Product;
import com.example.exception.ProductNotFoundException;
import com.example.service.ProductService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of the ProductService interface using an in-memory List
 * for data storage. This class uses Java Streams for search operations.
 */
@Service
public class ProductServiceImpl implements ProductService {
    // In-memory data store for products (acting as a temporary database)
    private static List<Product> productList=new ArrayList<>();

    /**
     * Initializes the product list with some sample data when the service bean is created.
     */
    @PostConstruct
    public void init()
    {
        productList.add(new Product(1, "Laptop", 55000, "Electronics"));
        productList.add(new Product(2, "Mobile", 30000, "Electronics"));
        productList.add(new Product(3, "Shirt", 1500, "Fashion"));
        // Note: IO.println is incorrect Java syntax and will cause a compilation error.
        // It should typically be System.out.println
        IO.println("----------ready to test all-------------");
    }

    /**
     * Adds a new product to the inventory.
     *
     * @param product The product entity to be saved.
     * @return The saved product object.
     */
    @Override
    public Product addProduct(Product product) {
        productList.add(product);
        return product;
    }

    /**
     * Retrieves all products currently in the inventory.
     *
     * @return A list of all products.
     */
    @Override
    public List<Product> findAllProducts() {
        return productList;
    }

    /**
     * Finds a specific product by its unique identifier.
     *
     * @param id The unique ID of the product to retrieve.
     * @return The product associated with the given ID.
     * @throws ProductNotFoundException if no product with the given ID is found.
     */
    @Override
    public Product findProductById(int id) {
        return productList.stream()
                .filter(product -> product.getId()==id)
                .findFirst()
                .orElseThrow(()->new ProductNotFoundException("Product with id "+id+" not found"));
    }

    /**
     * Updates the details of an existing product.
     *
     * @param id      The unique ID of the product to be updated.
     * @param product The object containing the new details for the product.
     * @return The updated product object.
     * @throws ProductNotFoundException if the product to update is not found.
     */
    @Override
    public Product updateProduct(int id, Product product) {
        Product existing = findProductById(id);
        // Update the fields of the existing product object
        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setCategory(product.getCategory());
        // Replace the old product reference in the list with the updated one
        productList.set(productList.indexOf(existing),existing);
        return existing;
    }

    /**
     * Removes a product from the inventory by its unique identifier.
     *
     * @param id The unique ID of the product to delete.
     * @return A confirmation message indicating the result of the deletion.
     * @throws ProductNotFoundException if the product to delete is not found.
     */
    @Override
    public String deleteProduct(int id) {
        Product p = findProductById(id);
        productList.remove(p);
        return "Product deleted successfully!";
    }

    /**
     * Searches for products whose name contains the given string (case-insensitive).
     *
     * @param name The name (or partial name) to search for.
     * @return A list of products matching the specified name.
     */
    @Override
    public List<Product> searchByName(String name) {
        return productList.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());

    }

    /**
     * Filters products based on their category (case-insensitive).
     *
     * @param category The category to filter products by.
     * @return A list of products belonging to the specified category.
     */
    @Override
    public List<Product> searchByCategory(String category) {
        return productList.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());

    }

    /**
     * Filters products that fall within a specific price range (inclusive).
     *
     * @param min The minimum price boundary.
     * @param max The maximum price boundary.
     * @return A list of products with a price between the min and max values.
     */
    @Override
    public List<Product> searchByPriceRange(double min, double max) {
        return productList.stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .collect(Collectors.toList());

    }
}