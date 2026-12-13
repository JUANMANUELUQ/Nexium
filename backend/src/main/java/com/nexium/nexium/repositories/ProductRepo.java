package com.nexium.nexium.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nexium.nexium.model.entity.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {

}
