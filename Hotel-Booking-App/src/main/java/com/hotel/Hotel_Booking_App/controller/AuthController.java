package com.hotel.Hotel_Booking_App.controller;

import com.hotel.Hotel_Booking_App.dto.auth.AuthResponse;
import com.hotel.Hotel_Booking_App.dto.auth.LoginRequest;
import com.hotel.Hotel_Booking_App.dto.auth.RegisterRequest;
import com.hotel.Hotel_Booking_App.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request){ return authService.register(request); }
    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request){ return authService.login(request); }
}
