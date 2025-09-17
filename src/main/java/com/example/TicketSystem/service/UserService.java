package com.example.TicketSystem.service;

import org.springframework.stereotype.Service;

import com.example.TicketSystem.entity.User;
import com.example.TicketSystem.repository.UserRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepo;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepo) { this.userRepo = userRepo; }

    public User register(String name, String email, String password) {
        if (userRepo.findByEmail(email).isPresent()) throw new RuntimeException("Email already exists");
        User u = new User();
        u.setName(name); u.setEmail(email); u.setPasswordHash(passwordEncoder.encode(password));
        return userRepo.save(u);
    }

    public Optional<User> login(String email, String password) {
        return userRepo.findByEmail(email).filter(u -> passwordEncoder.matches(password, u.getPasswordHash()));
    }
}
