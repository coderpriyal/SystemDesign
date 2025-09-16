package com.example.TicketSystem.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;


@Entity
@Table(name = "show_table")
public class Show {
@Id
@Column(columnDefinition = "uuid")
private UUID showId = UUID.randomUUID();


@ManyToOne(optional = false)
@JoinColumn(name = "movie_movie_id")
private Movie movie;


@ManyToOne(optional = false)
@JoinColumn(name = "theater_theater_id")
private Theater theater;


private Instant showTime;
private String screenNo;


public UUID getShowId() { return showId; }
public void setShowId(UUID showId) { this.showId = showId; }
public Movie getMovie() { return movie; }
public void setMovie(Movie movie) { this.movie = movie; }
public Theater getTheater() { return theater; }
public void setTheater(Theater theater) { this.theater = theater; }
public Instant getShowTime() { return showTime; }
public void setShowTime(Instant showTime) { this.showTime = showTime; }
public String getScreenNo() { return screenNo; }
public void setScreenNo(String screenNo) { this.screenNo = screenNo; }
}
