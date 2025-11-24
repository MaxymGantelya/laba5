package com.lab5.models;

import com.lab5.annotations.Range;
import com.lab5.annotations.Required;

public class Product {
    
    @Required(message = "Назва товару обов'язкова")
    private String name;

    @Range(min = 1, max = 10000)
    private double price;

    @Range(min = 0, max = 100, message = "Знижка має бути від 0 до 100%")
    private int discount;

    public Product(String name, double price, int discount) {
        this.name = name;
        this.price = price;
        this.discount = discount;
    }
}