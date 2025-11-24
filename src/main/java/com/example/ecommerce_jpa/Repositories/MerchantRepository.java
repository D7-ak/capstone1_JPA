package com.example.ecommerce_jpa.Repositories;

import com.example.ecommerce_jpa.Models.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MerchantRepository extends JpaRepository<Merchant,Integer> {
}
