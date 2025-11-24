package com.example.ecommerce_jpa.Repositories;

import com.example.ecommerce_jpa.Models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
}
