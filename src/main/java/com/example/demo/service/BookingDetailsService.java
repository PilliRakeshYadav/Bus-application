package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.BookingDetailsEntity;
import com.example.demo.repository.BookingDetailsRepository;
import com.example.demo.repository.BusDetailsRepository;
import com.example.demo.repository.CustomerDetailsRepository;

@Service
public class BookingDetailsService {

    @Autowired
    private BookingDetailsRepository bookingRepo;

    @Autowired
    private BusDetailsRepository busRepo; 
    
    @Autowired
    private CustomerDetailsRepository customerRepo;

  
    public void bookSeats(List<BookingDetailsEntity> bookings) {

        for (BookingDetailsEntity b : bookings) {

        
            if (b.getCustomerId() == null) {
                throw new RuntimeException("Customer ID is required");
            }

         
            boolean exists = bookingRepo.existsByBusNoAndSeatNoAndTravelDate(
                b.getBusNo(),
                b.getSeatNo(),
                b.getTravelDate()
            );

            if (exists) {
                throw new RuntimeException(
                    "Seat " + b.getSeatNo() + " already booked for bus " + b.getBusNo()
                );
            }

        
            busRepo.findByBusNo(b.getBusNo())
                   .stream()
                   .findFirst()
                   .ifPresent(bus -> {
                       b.setTravels(bus.getTravels());
                       b.setFromLocation(bus.getFrom());
                       b.setToLocation(bus.getTo());
                   });

           
            customerRepo.findById(b.getCustomerId())
                        .ifPresent(c -> {
                            b.setCustomerName(c.getCustomerName());
                            b.setGender(c.getGender());
                        });
        }

  
        bookingRepo.saveAll(bookings);
    }

    public List<BookingDetailsEntity> getBookedSeatDetails(String busNo, LocalDate date) {
        return bookingRepo.findByBusNoAndTravelDate(busNo, date);
    }

    public List<BookingDetailsEntity> getAllBookings() {
        return bookingRepo.findAll();
    }


    public void deleteById(Long id) {
        bookingRepo.deleteById(id);
    }

    public List<BookingDetailsEntity> getBookingsByCustomer(Long customerId) {
        return bookingRepo.findByCustomerId(customerId);
    }

    public List<BookingDetailsEntity> getBookingsByRoute(String from, String to) {
        return bookingRepo.findByFromLocationAndToLocation(from, to);
    }
}
