package com.hotel.Hotel_Booking_App.dto.room;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class RoomRequest {
    @NotBlank private String hotelId;
    @NotBlank private String type;
    @NotNull @DecimalMin("0.0") private BigDecimal price;
    @NotNull @Min(1) private Integer capacity;
    @NotNull @Min(1) private Integer totalUnits;
}
