package com.example.TicketSystem.entity;

import jakarta.persistence.*;
import java.util.UUID;


@Entity
@Table(name = "seat", uniqueConstraints = @UniqueConstraint(columnNames = {"show_id","seat_number"}))
public class Seat {
@Id
@Column(columnDefinition = "uuid")
private UUID seatId = UUID.randomUUID();


@ManyToOne(optional = false)
@JoinColumn(name = "show_id")
private Show show;


@Column(name = "seat_number")
private String seatNumber;


@Enumerated(EnumType.STRING)
private Status status = Status.AVAILABLE;


@Version
private Long version;


public enum Status { AVAILABLE, BOOKED }


public UUID getSeatId() { return seatId; }
public void setSeatId(UUID seatId) { this.seatId = seatId; }
public Show getShow() { return show; }
public void setShow(Show show) { this.show = show; }
public String getSeatNumber() { return seatNumber; }
public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
public Status getStatus() { return status; }
public void setStatus(Status status) { this.status = status; }
public Long getVersion() { return version; }
public void setVersion(Long version) { this.version = version; }
}