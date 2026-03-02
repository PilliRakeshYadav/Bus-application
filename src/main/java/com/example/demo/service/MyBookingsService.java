package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.BookingDetailsEntity;
import com.example.demo.entity.BusDetailsEntity;
import com.example.demo.entity.CustomerDetailsEntity;
import com.example.demo.entity.LoginEntity;
import com.example.demo.entity.MyBookingsEntity;
import com.example.demo.repository.BookingDetailsRepository;
import com.example.demo.repository.BusDetailsRepository;
import com.example.demo.repository.CustomerDetailsRepository;
import com.example.demo.repository.LoginRepository;

@Service
public class MyBookingsService {

    @Autowired
    private LoginRepository loginRepo;

    @Autowired
    private CustomerDetailsRepository customerRepo;

    @Autowired
    private BookingDetailsRepository bookingRepo;

    @Autowired
    private BusDetailsRepository busRepo;

    public List<MyBookingsEntity> getMyBookings(String email) {
        LoginEntity login = loginRepo.findByUsername(email).orElse(null);
        if (login == null) {
            return new ArrayList<>();
        }

        List<CustomerDetailsEntity> customers = customerRepo.findByEmail(email);
        if (customers.isEmpty()) {
            return new ArrayList<>();
        }

        List<MyBookingsEntity> result = new ArrayList<>();

        for (CustomerDetailsEntity customer : customers) {
            List<BookingDetailsEntity> bookings = bookingRepo.findByCustomerId(customer.getCustomerId());

            for (BookingDetailsEntity booking : bookings) {
                MyBookingsEntity dto = new MyBookingsEntity();
                dto.setCustomerName(customer.getCustomerName());
                dto.setDob(customer.getDob());
                dto.setMobileNo(customer.getMobileNo());
                dto.setEmail(customer.getEmail());

                dto.setBusNo(booking.getBusNo());
                dto.setSeatNo(booking.getSeatNo());
                dto.setSeatPrice(booking.getSeatPrice());
                dto.setTravelDate(booking.getTravelDate());

                List<BusDetailsEntity> buses = busRepo.findByBusNo(booking.getBusNo());
                if (!buses.isEmpty()) {
                    BusDetailsEntity bus = buses.get(0);
                    dto.setFrom(bus.getFrom()); 
                    dto.setTo(bus.getTo());
                    dto.setTravels(bus.getTravels());
                } else {
                    dto.setFrom("No data found");
                    dto.setTo("No data found");
                    dto.setTravels("No data found");
                }

                result.add(dto);
            }
        }

        return result;
    }
}
