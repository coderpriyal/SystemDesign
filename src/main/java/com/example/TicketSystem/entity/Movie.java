package com.example.TicketSystem.entity;

import jakarta.persistence.*;
import java.util.UUID;


@Entity
public class Movie {
@Id
@Column(columnDefinition = "uuid")
private UUID movieId = UUID.randomUUID();
private String title;
private String language;
private String genre;
private int durationMinutes;


public UUID getMovieId() { return movieId; }
public void setMovieId(UUID movieId) { this.movieId = movieId; }
public String getTitle() { return title; }
public void setTitle(String title) { this.title = title; }
public String getLanguage() { return language; }
public void setLanguage(String language) { this.language = language; }
public String getGenre() { return genre; }
public void setGenre(String genre) { this.genre = genre; }
public int getDurationMinutes() { return durationMinutes; }
public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
}
