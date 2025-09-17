package com.example.TicketSystem.dto;

public class AuthDto
{
public record RegisterRequest(String name, String email, String password) {}
public record LoginRequest(String email, String password) {}
public record AuthResponse(String message, String userId) {}

}
