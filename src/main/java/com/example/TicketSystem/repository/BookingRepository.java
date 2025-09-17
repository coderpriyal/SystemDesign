package com.example.TicketSystem.repository;

import com.example.TicketSystem.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BookingRepository extends JpaRepository<Booking, Long> { }
