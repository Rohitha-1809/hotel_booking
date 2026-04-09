package com.hotel.Hotel_Booking_App.repository;

import com.hotel.Hotel_Booking_App.model.Room;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface RoomRepository extends MongoRepository<Room, String> {
    List<Room> findByHotelId(String hotelId);
}
