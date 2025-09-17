package com.example.TicketSystem.entity;

import jakarta.persistence.*;

@Entity
public class Theater {
@Id
@Column(columnDefinition = "Long")
private Long theaterId;
private String name;
private String city;


public Long getTheaterId() { return theaterId; }
public void setTheaterId(Long theaterId) { this.theaterId = theaterId; }
public String getName() { return name; }
public void setName(String name) { this.name = name; }
public String getCity() { return city; }
public void setCity(String city) { this.city = city; }
}
