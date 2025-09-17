package com.example.TicketSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.TicketSystem.entity.Show;

import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {
    List<Show> findByMovie_MovieIdAndTheater_TheaterId(Long movieId, Long theaterId);
    List<Show> findByMovie_MovieId(Long movieId);
}

