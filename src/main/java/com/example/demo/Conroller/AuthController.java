package com.example.demo.Conroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Objects.DTO.UserDTO;
import com.example.demo.Service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;   

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserDTO user) {

        String token = authService.register(user);
        return token != null ? ResponseEntity.ok(token) : ResponseEntity.badRequest().body("User registered");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserDTO user) {
        String token = authService.login(user);
        return token != null ? ResponseEntity.ok(token) : ResponseEntity.badRequest().body("User login");
    }

    
}
