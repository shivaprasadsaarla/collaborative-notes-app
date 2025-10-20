package com.example.collaborative_notes_app.service;

import com.example.collaborative_notes_app.dto.AuthRequest;
import com.example.collaborative_notes_app.model.User;
import com.example.collaborative_notes_app.repository.UserRepository;
import com.example.collaborative_notes_app.util.MockJwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public String login(AuthRequest authRequest) {
        Optional<User> userOpt = userRepository.findByUsername(authRequest.getUsername());
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(authRequest.getPassword())) {
            return MockJwtUtil.generateToken(userOpt.get().getUsername());
        }
        throw new RuntimeException("Invalid credentials");
    }

    public void register(AuthRequest authRequest) {
        if (userRepository.findByUsername(authRequest.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        User user = new User(authRequest.getUsername(), authRequest.getPassword());
        userRepository.save(user);
    }
}