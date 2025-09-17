package com.example.TicketSystem.dto;

import java.util.List;

public class BookingDto {
    public record BookingRequest(Long userId, Long showId, List<String> seatNumbers) {}


}
