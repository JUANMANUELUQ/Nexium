package com.nexium.nexium.model.entity;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "Product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="name",nullable=false)
    private String name;
    @Column(name="price",nullable=false)
    private double price;
    @Column(name="quantity",nullable=false,check = @CheckConstraint(constraint = "quantity >= 0"))
    @ColumnDefault("0")
    private int quantity;
    @Column(name="cost",nullable=false,check = @CheckConstraint(constraint = "price >= 0"))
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
