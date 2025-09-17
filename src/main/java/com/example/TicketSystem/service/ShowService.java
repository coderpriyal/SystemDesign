package com.example.TicketSystem.service;

import org.springframework.stereotype.Service;

import com.example.TicketSystem.entity.Show;
import com.example.TicketSystem.repository.ShowRepository;

import java.util.List;

@Service
public class ShowService {
    private final ShowRepository showRepo;
    public ShowService(ShowRepository showRepo) { this.showRepo = showRepo; }
    public List<Show> findByMovieAndTheater(Long movieId, Long theaterId) { return showRepo.findByMovie_MovieIdAndTheater_TheaterId(movieId, theaterId); }
    public List<Show> findByMovie(Long movieId) { return showRepo.findByMovie_MovieId(movieId); }
}