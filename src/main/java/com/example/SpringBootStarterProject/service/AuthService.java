package com.example.SpringBootStarterProject.service;

import com.example.SpringBootStarterProject.auth.RegisterRequest;
import com.example.SpringBootStarterProject.user.Role;
import com.example.SpringBootStarterProject.user.User;
import com.example.SpringBootStarterProject.user.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Locale;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(RegisterRequest request) {
        String email = request.email().trim().toLowerCase();
        if (userRepository.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
        }
        User user = new User(email, passwordEncoder.encode(request.password()), Role.USER);
        return userRepository.save(user);
    }
}
