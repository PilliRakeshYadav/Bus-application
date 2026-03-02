package com.example.demo.controller;

import com.example.demo.entity.LoginEntity;
import com.example.demo.entity.CustomerDetailsEntity;
import com.example.demo.repository.LoginRepository;
import com.example.demo.repository.CustomerDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/signup")
@CrossOrigin(origins = "*")
public class SignUpController {

    @Autowired
    private LoginRepository loginRepository;

    @Autowired
    private CustomerDetailsRepository customerRepo;

    @PostMapping
    public ResponseEntity<String> signup(@RequestBody LoginEntity login) {
        if (loginRepository.existsByUsername(login.getUsername())) {
            return ResponseEntity.badRequest().body("Email already registered");
        }

        loginRepository.save(login);

        CustomerDetailsEntity customer = new CustomerDetailsEntity();
        customer.setCustomerName(login.getFirstName() + " " + login.getLastName());
        customer.setMobileNo(login.getMobile());
        customer.setDob(login.getDob());
        customer.setEmail(login.getUsername());
        customer.setGender("Not Specified");
        customer.setAddress("Not Provided");

        customerRepo.save(customer);

        return ResponseEntity.ok("Registration successful");
    }
}