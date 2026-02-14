package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.Jwtresponse;
import com.example.taskmanagement.dto.LoginRequest;
import com.example.taskmanagement.dto.MessageResponse;
import com.example.taskmanagement.dto.SignupRequest;
import com.example.taskmanagement.service.Authservice;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthController {
    
    @Autowired
    private Authservice authService;
    
    @PostMapping("/login")
    public ResponseEntity<Jwtresponse> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        Jwtresponse response = authService.authenticateUser(loginRequest);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/signup")
    public ResponseEntity<MessageResponse> registerUser(@Valid @RequestBody SignupRequest signupRequest) {
        MessageResponse response = authService.registerUser(signupRequest);
        return ResponseEntity.ok(response);
    }
}