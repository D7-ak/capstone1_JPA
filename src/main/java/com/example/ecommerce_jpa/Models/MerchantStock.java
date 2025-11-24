package com.example.ecommerce_jpa.Models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
@Table(name = "merchantStock")
public class MerchantStock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "product ID must not be empty")
    @Column(columnDefinition = "not null")
    private Integer productID;
    @NotEmpty(message = "merchant ID must not be empty")
    private Integer merchantID;
    @NotNull(message = "stock must not be empty")
    @Min(value = 10,message = "stock minimum value is 10")
    @Column(columnDefinition = "not null")
    private Integer stock;
}