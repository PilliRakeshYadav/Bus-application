package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.BookingDetailsEntity;
import com.example.demo.service.BookingDetailsService;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingDetailsController {

    @Autowired
    private BookingDetailsService bookingService;

    @PostMapping("/bookSeats")
    public ResponseEntity<String> bookSeats(
            @RequestBody List<BookingDetailsEntity> bookings) {

        bookingService.bookSeats(bookings);
        return ResponseEntity.ok("Booking Successful");
    }

    @GetMapping("/bookedSeats/{busNo}/{date}")
    public List<BookingDetailsEntity> getBookedSeats(
            @PathVariable String busNo,
            @PathVariable String date) {

        return bookingService.getBookedSeatDetails(
                busNo,
                LocalDate.parse(date)
        );
    }
    
    @GetMapping("/customer/{customerId}")
    public List<BookingDetailsEntity> getBookingsByCustomer(
            @PathVariable Long customerId) {
        return bookingService.getBookingsByCustomer(customerId);
    }
    
    


    @GetMapping
    public List<BookingDetailsEntity> getAllBookings() {
        return bookingService.getAllBookings();
    }
    
    @GetMapping("/route/{from}/{to}")
    public List<BookingDetailsEntity> getBookingsByRoute(
            @PathVariable String from,
            @PathVariable String to) {
        return bookingService.getBookingsByRoute(from, to);
    }


    @DeleteMapping("/{id}")
    public void cancelBooking(@PathVariable Long id) {
        bookingService.deleteById(id);
    }
}
