package com.hotel.Hotel_Booking_App.dto.hotel;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.util.List;

@Data
public class HotelRequest {
    @NotBlank private String name;
    @NotBlank private String location;
    @NotBlank private String description;
    private List<String> amenities;
}
