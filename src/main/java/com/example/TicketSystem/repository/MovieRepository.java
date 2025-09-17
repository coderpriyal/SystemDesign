package com.example.TicketSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.TicketSystem.entity.Movie;


public interface MovieRepository extends JpaRepository<Movie, Long> { }
