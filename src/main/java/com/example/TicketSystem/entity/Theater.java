package com.example.TicketSystem.entity;

import jakarta.persistence.*;
import java.util.UUID;


@Entity
public class Theater {
@Id
@Column(columnDefinition = "uuid")
private UUID theaterId = UUID.randomUUID();
private String name;
private String city;


public UUID getTheaterId() { return theaterId; }
public void setTheaterId(UUID theaterId) { this.theaterId = theaterId; }
public String getName() { return name; }
public void setName(String name) { this.name = name; }
public String getCity() { return city; }
public void setCity(String city) { this.city = city; }
}
