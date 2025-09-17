package com.example.TicketSystem.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import jakarta.persistence.LockModeType;
import java.util.List;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import com.example.TicketSystem.entity.Seat;

public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByShow_ShowId(Long showId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from Seat s where s.show.showId = :showId and s.seatNumber in :seatNumbers")
    List<Seat> findByShowIdAndSeatNumbersForUpdate(Long showId, List<String> seatNumbers);
}
