package com.example.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a Product entity in the application's inventory.
 * This class uses Lombok annotations to automatically generate boilerplate code
 * such as getters, setters, constructors, equals, hashCode, and toString methods.
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Product {
    /**
     * Unique identifier for the product.
     */
    private int id;

    /**
     * The name of the product.
     */
    private String name;

    /**
     * The price of the product.
     */
    private double price;

    /**
     * The category the product belongs to (e.g., Electronics, Fashion).
     */
    private String category;
}