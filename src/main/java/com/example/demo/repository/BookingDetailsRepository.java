package com.example.demo.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.BookingDetailsEntity;
import com.example.demo.entity.BusDetailsEntity;

public interface BookingDetailsRepository
        extends JpaRepository<BookingDetailsEntity, Long> {

    // 1️⃣ Check if a seat is already booked for a bus on a given date
    boolean existsByBusNoAndSeatNoAndTravelDate(
        String busNo,
        int seatNo,
        LocalDate travelDate
    );

    // 2️⃣ Find all bookings for a bus on a given date
    List<BookingDetailsEntity> findByBusNoAndTravelDate(
        String busNo,
        LocalDate travelDate
    );
    
    // 3️⃣ Find all bookings for a specific customer
    List<BookingDetailsEntity> findByCustomerId(Long customerId);
    
    List<BusDetailsEntity> findByBusNo(String busNo);
    
    List<BookingDetailsEntity> findByFromLocationAndToLocation(String fromLocation, String toLocation);

}
