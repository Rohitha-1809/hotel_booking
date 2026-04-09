package com.hotel.Hotel_Booking_App.repository;

import com.hotel.Hotel_Booking_App.model.Hotel;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface HotelRepository extends MongoRepository<Hotel, String> {
    List<Hotel> findByLocationContainingIgnoreCase(String location);
}
