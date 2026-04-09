package com.hotel.Hotel_Booking_App.dto.booking;

import com.hotel.Hotel_Booking_App.model.BookingStatus;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BookingResponse {
    private String id;
    private String bookingId;
    private String userId;
    private String roomId;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private BigDecimal totalPrice;
    private BookingStatus status;
}
