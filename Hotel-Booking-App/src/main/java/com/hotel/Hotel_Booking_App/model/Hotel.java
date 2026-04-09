package com.hotel.Hotel_Booking_App.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "hotels")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Hotel {
    @Id private String id;
    private String name;
    private String location;
    private String description;
    private List<String> amenities;
}
