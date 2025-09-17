package com.example.TicketSystem.service;

import org.springframework.stereotype.Service;

import com.example.TicketSystem.entity.Movie;
import com.example.TicketSystem.repository.MovieRepository;

import java.util.List;

@Service
public class MovieService {
    private final MovieRepository movieRepo;
    public MovieService(MovieRepository movieRepo) { this.movieRepo = movieRepo; }
    public List<Movie> listAll() { return movieRepo.findAll(); }
}
