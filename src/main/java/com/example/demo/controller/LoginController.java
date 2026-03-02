package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.LoginEntity;
import com.example.demo.repository.LoginRepository;

@RestController
@RequestMapping("/api/login")
@CrossOrigin
public class LoginController {

    @Autowired
    private LoginRepository loginRepository;

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody LoginEntity login) {

        if (loginRepository.existsByUsername(login.getUsername())) {
            return ResponseEntity.badRequest().body("Username already exists");
        }

        loginRepository.save(login);
        return ResponseEntity.ok("Registration successful");
    }

    @PostMapping("/signin")
    public ResponseEntity<String> signin(@RequestBody LoginEntity login) {

        return loginRepository
                .findByUsernameAndPassword(
                        login.getUsername(),
                        login.getPassword())
                .isPresent()
                ? ResponseEntity.ok("SUCCESS")
                : ResponseEntity.status(401).body("INVALID");
    }
}
