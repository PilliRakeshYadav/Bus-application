package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.entity.AdminEntity;
import com.example.demo.repository.AdminRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository repo;

    public void register(AdminEntity admin) {
        if (repo.existsByEmail(admin.getEmail())) {
            throw new RuntimeException("Email already registered");
        }
        repo.save(admin);
    }

    public boolean login(String email, String password) {
        return repo.findByEmailAndPassword(email, password).isPresent();
    }
}
