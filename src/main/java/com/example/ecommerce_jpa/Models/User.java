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
@Table(name = "user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty
    @Size(min = 5)
    @Column(name = "userName",columnDefinition = "varchar(5) not null")
    private String userName;
    @NotEmpty
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d).{7,}$")
    @Column(name = "password",columnDefinition = "varchar(7) not null check ( regexp_like('^(?=.*[A-Za-z])(?=.*\\d).{7,}$'))")
    private String password;
    @Email
    @NotEmpty
    @Column
    private String email;
    @NotEmpty
    @Pattern(regexp = "^(Admin|Customer)$")
    private String role;
    @NotNull
    @Positive
    private double balance;
}