package com.example.TicketSystem.entity;

import jakarta.persistence.*;


@Entity
public class Movie {
@Id
@Column(columnDefinition = "BINARY(16)")
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long  movieId;
private String title;
private String language;
private String genre;
@Column(name = "duration")
private int durationMinutes;


public Long getMovieId() { return movieId; }
public void setMovieId(Long movieId) { this.movieId = movieId; }
public String getTitle() { return title; }
public void setTitle(String title) { this.title = title; }
public String getLanguage() { return language; }
public void setLanguage(String language) { this.language = language; }
public String getGenre() { return genre; }
public void setGenre(String genre) { this.genre = genre; }
public int getDurationMinutes() { return durationMinutes; }
public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
}
