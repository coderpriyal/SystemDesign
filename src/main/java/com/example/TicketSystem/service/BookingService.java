package com.example.TicketSystem.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.TicketSystem.entity.Booking;
import com.example.TicketSystem.entity.Seat;
import com.example.TicketSystem.entity.Show;
import com.example.TicketSystem.entity.User;
import com.example.TicketSystem.repository.BookingRepository;
import com.example.TicketSystem.repository.SeatRepository;
import com.example.TicketSystem.repository.ShowRepository;
import com.example.TicketSystem.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class BookingService {
    private final SeatRepository seatRepo;
    private final BookingRepository bookingRepo;
    private final UserRepository userRepo;
    private final ShowRepository showRepo;

    public BookingService(SeatRepository seatRepo, BookingRepository bookingRepo, UserRepository userRepo, ShowRepository showRepo) {
        this.seatRepo = seatRepo;
        this.bookingRepo = bookingRepo;
        this.userRepo = userRepo;
        this.showRepo = showRepo;
    }

    @Transactional
    public List<Booking> bookSeats(Long userId, Long showId, List<String> seatNumbers) {
        List<Seat> seats = seatRepo.findByShowIdAndSeatNumbersForUpdate(showId, seatNumbers);
        if (seats.size() != seatNumbers.size()) {
            throw new RuntimeException("One or more seats not found");
        }
        for (Seat s : seats) {
            if (s.getStatus() != Seat.Status.AVAILABLE) {
                throw new RuntimeException("Seat not available: " + s.getSeatNumber());
            }
        }
        for (Seat s : seats) s.setStatus(Seat.Status.BOOKED);
        seatRepo.saveAll(seats);

        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Show show = showRepo.findById(showId).orElseThrow(() -> new RuntimeException("Show not found"));

        List<Booking> bookings = new ArrayList<>();
        for (Seat s : seats) {
            Booking b = new Booking();
            b.setUser(user); b.setShow(show); b.setSeat(s);
            bookings.add(b);
        }
        bookingRepo.saveAll(bookings);

        // Mock payment success. If payment failed, throw to rollback.
        return bookings;
    }

    public List<Seat> getSeatsForShow(Long showId) { return seatRepo.findByShow_ShowId(showId); }
}
