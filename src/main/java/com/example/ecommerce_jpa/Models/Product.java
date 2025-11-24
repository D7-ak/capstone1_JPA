package com.example.ecommerce_jpa.Models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "name must not be empty")
    @Size(min = 3,message = "name must be more than 3 characters")
    @Column(name = "name", columnDefinition = "varchar(3) not null")
    private String name;
    @NotNull(message = "price must not be empty")
    @Positive(message = "price must be a positive number ")
    @Column(name = "price", columnDefinition = "DECIMAL(10, 2) not null")
    private double price;
    @NotEmpty(message = "category ID must not be empty")
    @Column(name = "categoryID",columnDefinition = "not null")
    private Integer  categoryID;
}
