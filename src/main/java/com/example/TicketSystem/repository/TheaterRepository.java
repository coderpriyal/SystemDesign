package com.example.TicketSystem.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.TicketSystem.entity.Theater;

import java.util.List;

public interface TheaterRepository extends JpaRepository<Theater, Long> {
    List<Theater> findByCity(String city);
}
