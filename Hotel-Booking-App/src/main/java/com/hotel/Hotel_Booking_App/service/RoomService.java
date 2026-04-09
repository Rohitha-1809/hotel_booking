package com.hotel.Hotel_Booking_App.service;

import com.hotel.Hotel_Booking_App.dto.room.RoomAvailabilityResponse;
import com.hotel.Hotel_Booking_App.dto.room.RoomRequest;
import com.hotel.Hotel_Booking_App.model.BookingStatus;
import com.hotel.Hotel_Booking_App.repository.BookingRepository;
import com.hotel.Hotel_Booking_App.model.Room;
import com.hotel.Hotel_Booking_App.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;

    public List<RoomAvailabilityResponse> getByHotel(String hotelId, LocalDate checkIn, LocalDate checkOut){
        return roomRepository.findByHotelId(hotelId).stream().map(room -> {
            int totalUnits = room.getTotalUnits() == null ? 1 : room.getTotalUnits();
            int overlappingBookings = 0;
            if (checkIn != null && checkOut != null) {
                overlappingBookings = bookingRepository
                        .findByRoomIdAndCheckInLessThanAndCheckOutGreaterThanAndStatus(
                                room.getId(), checkOut, checkIn, BookingStatus.CONFIRMED)
                        .size();
            }
            int availableUnits = Math.max(totalUnits - overlappingBookings, 0);
            return RoomAvailabilityResponse.builder()
                    .id(room.getId())
                    .hotelId(room.getHotelId())
                    .type(room.getType())
                    .price(room.getPrice())
                    .capacity(room.getCapacity())
                    .totalUnits(totalUnits)
                    .availableUnits(availableUnits)
                    .build();
        }).toList();
    }

    public Room create(RoomRequest request){
        return roomRepository.save(Room.builder()
                .hotelId(request.getHotelId())
                .type(request.getType())
                .price(request.getPrice())
                .capacity(request.getCapacity())
                .totalUnits(request.getTotalUnits())
                .build());
    }
}
