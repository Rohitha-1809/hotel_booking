package com.hotel.Hotel_Booking_App.dto.booking;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class BookingRequest {
    @NotBlank private String roomId;
    @NotNull @Future private LocalDate checkIn;
    @NotNull @Future private LocalDate checkOut;
}
