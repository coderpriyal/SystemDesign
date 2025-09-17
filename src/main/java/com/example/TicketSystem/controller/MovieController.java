package com.example.TicketSystem.controller;
import org.springframework.web.bind.annotation.*;
import com.example.TicketSystem.entity.Movie;
import com.example.TicketSystem.service.MovieService;
import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {
    private final MovieService movieService;
    public MovieController(MovieService movieService) { this.movieService = movieService; }

    @GetMapping
    public List<Movie> listMovies(@RequestParam(required = false) String city) {
        return movieService.listAll();
    }
}

