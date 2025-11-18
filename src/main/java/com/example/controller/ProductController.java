package com.example.controller;

import com.example.entity.Product;
import com.example.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@Tag(name = "Product Controller", description = "CRUD and Search APIs for Product Management")
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Add a new product")
    public Product add(@RequestBody Product product) {
        return service.addProduct(product);
    }

    @GetMapping("{id}")
    @Operation(summary = "Get product by ID")
    public Product getById(@PathVariable int id) {
        return service.findProductById(id);
    }

    @GetMapping
    @Operation(summary = "Get all products")
    public List<Product> getAll() {
        return service.findAllProducts();
    }

    @PutMapping("{id}")
    @Operation(summary = "Update product")
    public Product update(@PathVariable int id, @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    @DeleteMapping("{id}")
    @Operation(summary = "Delete product")
    public String delete(@PathVariable int id) {
        return service.deleteProduct(id);
    }

    // Custom Search
    @GetMapping("/search/name/{name}")
    @Operation(summary = "Search product by name")
    public List<Product> searchName(@PathVariable String name) {
        return service.searchByName(name);
    }

    @GetMapping("/search/category/{cat}")
    @Operation(summary = "Search product by category")
    public List<Product> searchCategory(@PathVariable String cat) {
        return service.searchByCategory(cat);
    }
    @Operation(summary = "Search product by price range (min & max)")
    @GetMapping("/search/pricerange")
    public List<Product> searchPrice(@RequestParam double min, @RequestParam double max) {
        return service.searchByPriceRange(min, max);
    }
}