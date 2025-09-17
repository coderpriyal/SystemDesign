package com.example.TicketSystem.controller;

import org.springframework.web.bind.annotation.*;

// Update the import to match the actual package and class name
// Example: If BookingRequest is in com.example.TicketSystem.dto
import com.example.TicketSystem.dto.BookingDto.BookingRequest;
import com.example.TicketSystem.entity.Booking;
import com.example.TicketSystem.service.BookingService;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {
    private final BookingService bookingService;
    public BookingController(BookingService bookingService) { this.bookingService = bookingService; }

    @PostMapping
    public List<Booking> book(@RequestBody BookingRequest req) {
        return bookingService.bookSeats(req.userId(), req.showId(), req.seatNumbers());
    }
}

