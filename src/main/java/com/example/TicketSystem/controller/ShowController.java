package com.example.TicketSystem.controller;
import org.springframework.web.bind.annotation.*;
import com.example.TicketSystem.entity.Seat;
import com.example.TicketSystem.entity.Show;
import com.example.TicketSystem.service.BookingService;
import com.example.TicketSystem.service.ShowService;

import java.util.List;

@RestController
@RequestMapping("/shows")
public class ShowController {
    private final ShowService showService;
    private final BookingService bookingService;

    public ShowController(ShowService showService, BookingService bookingService) { this.showService = showService; this.bookingService = bookingService; }

    @GetMapping
    public List<Show> getShows(@RequestParam(required = false) Long movieId, @RequestParam(required = false) Long theaterId) {
        if (movieId != null && theaterId != null) return showService.findByMovieAndTheater(movieId, theaterId);
        if (movieId != null) return showService.findByMovie(movieId);
        return List.of();
    }

    @GetMapping("/{id}/seats")
    public List<Seat> getSeats(@PathVariable Long id) { return bookingService.getSeatsForShow(id); }
}
