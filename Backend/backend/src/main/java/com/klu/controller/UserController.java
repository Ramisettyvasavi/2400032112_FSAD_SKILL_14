package com.klu.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.entity.User;
import com.klu.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    @Autowired
    private UserService userService;

    // Register new user
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody User user) {
        Map<String, Object> response = new HashMap<>();

        User savedUser = userService.registerUser(user);

        if (savedUser != null) {
            response.put("message", "Registration successful");
            response.put("user", savedUser);
        } else {
            response.put("message", "Registration failed");
            response.put("user", null);
        }

        return response;
    }

    // Login user
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody User user) {
        Map<String, Object> response = new HashMap<>();

        User loggedInUser = userService.loginUser(user.getUsername(), user.getPassword());

        if (loggedInUser != null) {
            response.put("message", "Login successful");
            response.put("user", loggedInUser);
        } else {
            response.put("message", "Invalid username or password");
            response.put("user", null);
        }

        return response;
    }

    // Get profile by username
    @GetMapping("/profile/{username}")
    public Map<String, Object> getProfile(@PathVariable String username) {
        Map<String, Object> response = new HashMap<>();

        User user = userService.getUserByUsername(username);

        if (user != null) {
            response.put("message", "User found");
            response.put("user", user);
        } else {
            response.put("message", "User not found");
            response.put("user", null);
        }

        return response;
    }

    // Get user by id
    @GetMapping("/{id}")
    public Map<String, Object> getUserById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();

        User user = userService.getUserById(id);

        if (user != null) {
            response.put("message", "User found");
            response.put("user", user);
        } else {
            response.put("message", "User not found");
            response.put("user", null);
        }

        return response;
    }
}