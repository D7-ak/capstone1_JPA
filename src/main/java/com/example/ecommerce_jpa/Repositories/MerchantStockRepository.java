package com.example.ecommerce_jpa.Repositories;

import com.example.ecommerce_jpa.Models.MerchantStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MerchantStockRepository extends JpaRepository<MerchantStock,Integer> {
}
