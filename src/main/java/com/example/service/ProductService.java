package com.example.service;

import com.example.entity.Product;

import java.util.List;

/**
 * Service interface for managing Product entities and performing business logic.
 */
public interface ProductService {

    /**
     * Adds a new product to the inventory.
     *
     * @param product The product entity to be saved.
     * @return The saved product object.
     */
    Product addProduct(Product product);

    /**
     * Retrieves all products currently in the inventory.
     *
     * @return A list of all products.
     */
    List<Product> findAllProducts();

    /**
     * Finds a specific product by its unique identifier.
     *
     * @param id The unique ID of the product to retrieve.
     * @return The product associated with the given ID.
     */
    Product findProductById(int id);

    /**
     * Updates the details of an existing product.
     *
     * @param id      The unique ID of the product to be updated.
     * @param product The object containing the new details for the product.
     * @return The updated product object.
     */
    Product updateProduct(int id, Product product);

    /**
     * Removes a product from the inventory by its unique identifier.
     *
     * @param id The unique ID of the product to delete.
     * @return A confirmation message indicating the result of the deletion.
     */
    String deleteProduct(int id);

    // Custom search operations using Stream API

    /**
     * Searches for products that match the given name.
     *
     * @param name The name (or partial name) to search for.
     * @return A list of products matching the specified name.
     */
    List<Product> searchByName(String name);

    /**
     * Filters products based on their category.
     *
     * @param category The category to filter products by.
     * @return A list of products belonging to the specified category.
     */
    List<Product> searchByCategory(String category);

    /**
     * Filters products that fall within a specific price range.
     *
     * @param min The minimum price boundary.
     * @param max The maximum price boundary.
     * @return A list of products with a price between the min and max values.
     */
    List<Product> searchByPriceRange(double min, double max);
}