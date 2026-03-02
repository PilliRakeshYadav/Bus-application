package com.example.demo.controller;

import com.example.demo.entity.MyBookingsEntity;
import com.example.demo.service.MyBookingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


    @RestController
    @RequestMapping("/api/mybookings")
    @CrossOrigin(origins = "*")
    public class MyBookingsController {

        @Autowired
        private MyBookingsService myBookingsService;

        @GetMapping
        public ResponseEntity<?> getMyBookings(@RequestParam String email) {
            List<MyBookingsEntity> bookings = myBookingsService.getMyBookings(email);
            if (bookings.isEmpty()) {
                return ResponseEntity.ok(Map.of("message", "No bookings found"));
            }
            return ResponseEntity.ok(bookings);
        }
    }

