package com.example.demo.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entity.AdminEntity;
import com.example.demo.service.AdminService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin
public class AdminController {

    @Autowired
    private AdminService service;

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody AdminEntity admin) {
        service.register(admin);
        return ResponseEntity.ok("Admin Registered Successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> data) {

        boolean success = service.login(
            data.get("email"),
            data.get("password")
        );

        if (success) {
            return ResponseEntity.ok("Login Success");
        } else {
            return ResponseEntity.status(401).body("Invalid Credentials");
        }
    }
}
