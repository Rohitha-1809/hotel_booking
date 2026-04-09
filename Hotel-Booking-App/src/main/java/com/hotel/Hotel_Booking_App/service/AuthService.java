package com.hotel.Hotel_Booking_App.service;

import com.hotel.Hotel_Booking_App.dto.auth.*;
import com.hotel.Hotel_Booking_App.exception.ApiException;
import com.hotel.Hotel_Booking_App.model.Role;
import com.hotel.Hotel_Booking_App.model.User;
import com.hotel.Hotel_Booking_App.repository.UserRepository;
import com.hotel.Hotel_Booking_App.security.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final EmailService emailService;

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) throw new ApiException("Email already exists");
        User user = userRepository.save(User.builder().name(request.getName()).email(request.getEmail()).password(passwordEncoder.encode(request.getPassword())).role(Role.ROLE_USER).build());
        String token = jwtService.generateToken(user.getEmail());
        emailService.sendEmail(user.getEmail(), "Welcome", "Registration successful.");
        log.info("User registered: {}", user.getEmail());
        return AuthResponse.builder().token(token).userId(user.getId()).email(user.getEmail()).role(user.getRole()).build();
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new ApiException("Invalid credentials"));
        log.info("User login: {}", user.getEmail());
        return AuthResponse.builder().token(jwtService.generateToken(user.getEmail())).userId(user.getId()).email(user.getEmail()).role(user.getRole()).build();
    }
}
