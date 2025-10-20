package com.example.collaborative_notes_app.controller;

import com.example.collaborative_notes_app.dto.AuthRequest;
import com.example.collaborative_notes_app.service.AuthService;
import com.example.collaborative_notes_app.model.User;
import com.example.collaborative_notes_app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;
    @Autowired
    private UserRepository userRepository;

   @PostMapping(value = "/login", produces = "application/json")
public ResponseEntity<Map<String, String>> login(@RequestBody AuthRequest authRequest) {
    String token = authService.login(authRequest);
    
    // Get user details (add this to your service)
    User user = userRepository.findByUsername(authRequest.getUsername())
        .orElseThrow(() -> new RuntimeException("User not found"));
    
    Map<String, String> response = new HashMap<>();
    response.put("token", token);
    response.put("userId", user.getId().toString());
    response.put("username", user.getUsername());
    
    return ResponseEntity.ok(response);
}

   @PostMapping(value = "/register", produces = "application/json")
public ResponseEntity<Map<String, String>> register(@RequestBody AuthRequest authRequest) {
    authService.register(authRequest);
    Map<String, String> response = new HashMap<>();
    response.put("message", "User registered successfully");
    return ResponseEntity.ok(response);
}
}