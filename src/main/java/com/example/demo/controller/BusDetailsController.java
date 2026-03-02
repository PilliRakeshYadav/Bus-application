package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.BusDetailsEntity;
import com.example.demo.service.BusDetailsService;

@RestController
@RequestMapping("api/Buses")
@CrossOrigin
public class BusDetailsController {

    @Autowired
    private BusDetailsService busDetailsService;

    @PostMapping
    public BusDetailsEntity saveBusDetailsEntity(
            @RequestBody BusDetailsEntity busDetailsEntity) {
        return busDetailsService.saveBusDetailsEntity(busDetailsEntity);
    }

    @GetMapping
    public List<BusDetailsEntity> getAllBuses() {
        return busDetailsService.getAllBuses();
    }

    @PutMapping("/{id}")
    public BusDetailsEntity updateBusDetailsEntity(
            @PathVariable Long id,
            @RequestBody BusDetailsEntity busDetailsEntity) {
        return busDetailsService.updateBusDetailsEntity(id, busDetailsEntity);
    }

    @DeleteMapping("/{id}")
    public String deleteBusDetailsEntity(@PathVariable Long id) {
        busDetailsService.deleteBusDetailsEntity(id);
        return "Bus Deleted Successfully";
    }
}
