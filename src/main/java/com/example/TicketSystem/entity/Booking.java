package com.example.TicketSystem.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class Booking {
    @Id
    @Column(columnDefinition = "Long")
    private Long bookingId;

    @ManyToOne(optional = false)
    private User user;

    @ManyToOne(optional = false)
    private Show show;

    @ManyToOne(optional = false)
    private Seat seat;

    @Enumerated(EnumType.STRING)
    private Status status = Status.CONFIRMED;

    private Instant bookingTime = Instant.now();

    public enum Status { CONFIRMED, CANCELLED }

    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Show getShow() { return show; }
    public void setShow(Show show) { this.show = show; }
    public Seat getSeat() { return seat; }
    public void setSeat(Seat seat) { this.seat = seat; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public Instant getBookingTime() { return bookingTime; }
    public void setBookingTime(Instant bookingTime) { this.bookingTime = bookingTime; }
}
