package com.example.ecommerce_jpa.Controllers;

import com.example.ecommerce_jpa.ApiResponse.ApiResponse;
import com.example.ecommerce_jpa.Models.User;
import com.example.ecommerce_jpa.Services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers(){
        List<User> users = userService.getAll();
        if(users.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("no users yet"));
        }
        return ResponseEntity.status(200).body(users);
    }


}
