package com.hotel.Hotel_Booking_App.repository;

import com.hotel.Hotel_Booking_App.model.Booking;
import com.hotel.Hotel_Booking_App.model.BookingStatus;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends MongoRepository<Booking, String> {
    List<Booking> findByUserId(String userId);
    List<Booking> findByRoomIdAndCheckInLessThanAndCheckOutGreaterThan(String roomId, LocalDate checkOut, LocalDate checkIn);
    List<Booking> findByRoomIdAndCheckInLessThanAndCheckOutGreaterThanAndStatus(
            String roomId, LocalDate checkOut, LocalDate checkIn, BookingStatus status);
}
