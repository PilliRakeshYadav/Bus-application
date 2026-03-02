package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.BusDetailsEntity;
import com.example.demo.repository.BusDetailsRepository;

@Service
public class BusDetailsService {
    @Autowired
    private BusDetailsRepository busDetailsRepository;

    public BusDetailsEntity saveBusDetailsEntity(BusDetailsEntity busDetailsEntity) {
        return busDetailsRepository.save(busDetailsEntity);
    }

    public List<BusDetailsEntity> getAllBuses() {
        return busDetailsRepository.findAll();
    }

    public BusDetailsEntity getBusById(Long id) {
        return busDetailsRepository.findById(id).orElse(null);
    }

    public BusDetailsEntity updateBusDetailsEntity(Long id, BusDetailsEntity bus) {
        BusDetailsEntity existing =
                busDetailsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        existing.setBusNo(bus.getBusNo());
        existing.setFrom(bus.getFrom()); 
        existing.setTo(bus.getTo());
        existing.setState(bus.getState());
        existing.setBusType(bus.getBusType());
        existing.setSeatType(bus.getSeatType());
        existing.setTravels(bus.getTravels());
        existing.setDepartureTime(bus.getDepartureTime());
        existing.setArrivalTime(bus.getArrivalTime());
        existing.setTicketPrice(bus.getTicketPrice());

        return busDetailsRepository.save(existing);
    }

    public void deleteBusDetailsEntity(Long id) {
        busDetailsRepository.deleteById(id);
    }
}

