package com.hotel.Hotel_Booking_App.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Document(collection = "rooms")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Room {
    @Id private String id;
    private String hotelId;
    private String type;
    private BigDecimal price;
    private Integer capacity;
    private Integer totalUnits;
}
