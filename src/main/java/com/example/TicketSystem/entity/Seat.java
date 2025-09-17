package com.example.TicketSystem.entity;

import jakarta.persistence.*;


@Entity
@Table(name = "seat", uniqueConstraints = @UniqueConstraint(columnNames = {"show_id","seat_number"}))
public class Seat {
@Id
@Column(columnDefinition = "Long")
private Long seatId;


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


public Long getSeatId() { return seatId; }
public void setSeatId(Long seatId) { this.seatId = seatId; }
public Show getShow() { return show; }
public void setShow(Show show) { this.show = show; }
public String getSeatNumber() { return seatNumber; }
public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
public Status getStatus() { return status; }
public void setStatus(Status status) { this.status = status; }
public Long getVersion() { return version; }
public void setVersion(Long version) { this.version = version; }
}