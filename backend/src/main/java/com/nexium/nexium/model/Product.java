package com.nexium.nexium.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Product {

    private Long id;
    private String name;
    private double price;
    private int quantity;
    private double cost;

    @Builder
    public Product(Long id, String name, double price, int quantity, double cost) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.cost = cost;
    }
}
