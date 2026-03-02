package com.example.demo.repository;

import com.example.demo.entity.BusDetailsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface BusDetailsRepository extends JpaRepository<BusDetailsEntity, Long> {
    List<BusDetailsEntity> findByBusNo(String busNo);
}
