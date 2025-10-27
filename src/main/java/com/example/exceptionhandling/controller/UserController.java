package com.example.exceptionhandling.controller;

import com.example.exceptionhandling.exception.CustomException;
import com.example.exceptionhandling.exception.ResourceNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{id}")
    public Map<String, Object> getUser(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }
        
        if (id == 999) {
            throw new ResourceNotFoundException("User with ID " + id + " not found");
        }
        
        if (id == 500) {
            throw new CustomException("Internal server error occurred while fetching user");
        }
        
        response.put("id", id);
        response.put("name", "User " + id);
        response.put("email", "user" + id + "@example.com");
        
        return response;
    }
    
    @PostMapping
    public Map<String, Object> createUser(@RequestBody Map<String, String> userData) {
        Map<String, Object> response = new HashMap<>();
        
        String name = userData.get("name");
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("User name is required");
        }
        
        response.put("message", "User created successfully");
        response.put("name", name);
        
        return response;
    }
    
    @GetMapping("/error")
    public Map<String, Object> triggerError() {
        throw new CustomException("This endpoint always throws an exception for testing purposes");
    }
}
