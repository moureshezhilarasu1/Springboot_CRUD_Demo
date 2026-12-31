package com.samplespringboot.demo.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import com.samplespringboot.demo.model.User;
import java.util.List;
import com.samplespringboot.demo.repository.UserRepository;
import java.util.stream.Collectors;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import com.samplespringboot.demo.entity.UserEntity;
import com.samplespringboot.demo.exception.ResourceNotFoundException;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserRepository userRepository;

    UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/getUsers")
    public List<User> getUsers() {
        return userRepository.findAll().stream()
                .map(userEntity -> new User(userEntity.getId(), userEntity.getName(), userEntity.getEmail()))
                .collect(Collectors.toList());
    }

    @PostMapping("/createUser")
    public UserEntity CreateUser(@RequestBody UserEntity user) {
        userRepository.save(user);
        return user;
    }

    @PutMapping("/updateUser/{id}")
    public UserEntity updateUser(@PathVariable Long id, @RequestBody UserEntity user) {
        user.setId(id);
        userRepository.save(user);
        return user;
    }

    @GetMapping("/getUserById/{id}")
    public UserEntity getUserById(@PathVariable Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    @GetMapping("/deleteUser/{id}")
    public UserEntity deleteUser(@PathVariable Long id) {
        UserEntity user = userRepository.findById(id).orElse(null);
        if (user != null) {
            userRepository.delete(user);
        }
        return user;
    }
}
