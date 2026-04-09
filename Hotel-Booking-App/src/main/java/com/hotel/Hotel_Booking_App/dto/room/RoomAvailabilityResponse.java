package com.hotel.Hotel_Booking_App.dto.room;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class RoomAvailabilityResponse {
    private String id;
    private String hotelId;
    private String type;
    private BigDecimal price;
    private Integer capacity;
    private Integer totalUnits;
    private Integer availableUnits;
}
