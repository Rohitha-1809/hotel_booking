package com.hotel.Hotel_Booking_App.dto.auth;

import com.hotel.Hotel_Booking_App.model.Role;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AuthResponse {
    private String token;
    private String userId;
    private String email;
    private Role role;
}
