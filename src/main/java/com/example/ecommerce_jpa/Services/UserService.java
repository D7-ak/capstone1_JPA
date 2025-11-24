package com.example.ecommerce_jpa.Services;

import com.example.ecommerce_jpa.Models.User;
import com.example.ecommerce_jpa.Repositories.UserRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> getAll(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        userRepository.save(user);
    }

    public boolean updateUser(Integer id,User user){
        User oldUser = userRepository.getById(id);
        if(oldUser==null){
            return false;
        }
        oldUser.setUserName(user.getUserName());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setBalance(user.getBalance());
        userRepository.save(oldUser);
        return true;
    }

    public boolean deleteUser(Integer id){
        User user = userRepository.getById(id);
        if(user==null){
            return false;
        }
        userRepository.delete(user);
        return true;
    }

}

