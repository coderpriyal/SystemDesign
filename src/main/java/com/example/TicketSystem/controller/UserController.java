package com.example.TicketSystem.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.TicketSystem.dto.AuthDto.*;
import com.example.TicketSystem.entity.User;
import com.example.TicketSystem.service.UserService;
@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService) { this.userService = userService; }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        User u = userService.register(req.name(), req.email(), req.password());
        return ResponseEntity.status(201).body(new AuthResponse("Registered", u.getUserId().toString()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        return userService.login(req.email(), req.password())
                .map(u -> ResponseEntity.ok(new AuthResponse("Login successful", u.getUserId().toString())))
                .orElse(ResponseEntity.status(401).body(new AuthResponse("Invalid credentials", null)));
    }
}
