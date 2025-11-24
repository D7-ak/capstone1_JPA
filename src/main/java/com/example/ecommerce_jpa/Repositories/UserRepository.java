package com.example.ecommerce_jpa.Repositories;

import com.example.ecommerce_jpa.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
}