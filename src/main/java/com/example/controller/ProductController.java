package com.example.controller;

import com.example.entity.Product;
import com.example.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing Product operations.
 * Provides standard CRUD (Create, Read, Update, Delete) endpoints
 * and custom search functionalities.
 */
@RestController
@RequestMapping("/products")
@Tag(name = "Product Controller", description = "CRUD and Search APIs for Product Management")
public class ProductController {

    @Autowired
    private ProductService service;

    /**
     * Endpoint to add a new product to the inventory.
     * Maps to: POST /products
     *
     * @param product The product object passed in the request body.
     * @return The newly created product object.
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Add a new product")
    public Product add(@RequestBody Product product) {
        return service.addProduct(product);
    }

    /**
     * Endpoint to retrieve a product by its unique ID.
     * Maps to: GET /products/{id}
     *
     * @param id The unique ID of the product.
     * @return The product object matching the ID.
     */
    @GetMapping("{id}")
    @Operation(summary = "Get product by ID")
    public Product getById(@PathVariable int id) {
        return service.findProductById(id);
    }

    /**
     * Endpoint to retrieve all products in the inventory.
     * Maps to: GET /products
     *
     * @return A list of all product objects.
     */
    @GetMapping
    @Operation(summary = "Get all products")
    public List<Product> getAll() {
        return service.findAllProducts();
    }

    /**
     * Endpoint to update an existing product.
     * Maps to: PUT /products/{id}
     *
     * @param id The ID of the product to update.
     * @param product The updated product details from the request body.
     * @return The updated product object.
     */
    @PutMapping("{id}")
    @Operation(summary = "Update product")
    public Product update(@PathVariable int id, @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    /**
     * Endpoint to delete a product by its ID.
     * Maps to: DELETE /products/{id}
     *
     * @param id The ID of the product to delete.
     * @return A status message confirming the deletion.
     */
    @DeleteMapping("{id}")
    @Operation(summary = "Delete product")
    public String delete(@PathVariable int id) {
        return service.deleteProduct(id);
    }

    // Custom Search

    /**
     * Endpoint to search for products containing a specific name (case-insensitive).
     * Maps to: GET /products/search/name/{name}
     *
     * @param name The name or partial name to search for.
     * @return A list of matching products.
     */
    @GetMapping("/search/name/{name}")
    @Operation(summary = "Search product by name")
    public List<Product> searchName(@PathVariable String name) {
        return service.searchByName(name);
    }

    /**
     * Endpoint to search for products belonging to a specific category.
     * Maps to: GET /products/search/category/{cat}
     *
     * @param cat The category to filter by.
     * @return A list of products in the specified category.
     */
    @GetMapping("/search/category/{cat}")
    @Operation(summary = "Search product by category")
    public List<Product> searchCategory(@PathVariable String cat) {
        return service.searchByCategory(cat);
    }

    /**
     * Endpoint to search for products within a specified minimum and maximum price range.
     * Maps to: GET /products/search/pricerange?min={value}&max={value}
     *
     * @param min The minimum price boundary.
     * @param max The maximum price boundary.
     * @return A list of products within the given price range.
     */
    @Operation(summary = "Search product by price range (min & max)")
    @GetMapping("/search/pricerange")
    public List<Product> searchPrice(@RequestParam double min, @RequestParam double max) {
        return service.searchByPriceRange(min, max);
    }
}