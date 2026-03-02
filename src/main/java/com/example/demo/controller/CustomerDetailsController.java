package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.CustomerDetailsEntity;
import com.example.demo.repository.CustomerDetailsRepository;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "*")
public class CustomerDetailsController {

    @Autowired
    private CustomerDetailsRepository repository;

    @PostMapping("/customerDetails")
    public CustomerDetailsEntity saveCustomer(@RequestBody CustomerDetailsEntity customer) {
        System.out.println(
            "Name=" + customer.getCustomerName() +
            ", Gender=" + customer.getGender() +
            ", Mobile=" + customer.getMobileNo() +
            ", Email=" + customer.getEmail()
        );
        return repository.save(customer);
    }

    
    @GetMapping
    public List<CustomerDetailsEntity> getAllCustomers() {
        return repository.findAll();
    }

    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable Long id) {
        repository.deleteById(id);
    }
    
    
}
