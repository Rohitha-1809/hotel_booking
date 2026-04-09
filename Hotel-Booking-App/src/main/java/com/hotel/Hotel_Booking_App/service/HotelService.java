package com.hotel.Hotel_Booking_App.service;

import com.hotel.Hotel_Booking_App.dto.hotel.HotelRequest;
import com.hotel.Hotel_Booking_App.exception.ResourceNotFoundException;
import com.hotel.Hotel_Booking_App.model.BookingStatus;
import com.hotel.Hotel_Booking_App.model.Hotel;
import com.hotel.Hotel_Booking_App.repository.BookingRepository;
import com.hotel.Hotel_Booking_App.repository.HotelRepository;
import com.hotel.Hotel_Booking_App.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class HotelService {
    private final HotelRepository hotelRepository;
    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;

    public List<Hotel> getHotels(String location, LocalDate checkIn, LocalDate checkOut){
        List<Hotel> hotels = (location==null||location.isBlank())?hotelRepository.findAll():hotelRepository.findByLocationContainingIgnoreCase(location);
        if (checkIn == null || checkOut == null) {
            return hotels;
        }
        return hotels.stream().filter(hotel -> roomRepository.findByHotelId(hotel.getId()).stream().anyMatch(room ->
                bookingRepository.findByRoomIdAndCheckInLessThanAndCheckOutGreaterThanAndStatus(
                        room.getId(), checkOut, checkIn, BookingStatus.CONFIRMED).size() < (room.getTotalUnits() == null ? 1 : room.getTotalUnits())
        )).toList();
    }
    public Hotel getById(String id){ return hotelRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Hotel not found")); }
    public Hotel create(HotelRequest request){
        Hotel hotel = hotelRepository.save(Hotel.builder().name(request.getName()).location(request.getLocation()).description(request.getDescription()).amenities(request.getAmenities()).build());
        log.info("Hotel created: {}", hotel.getId());
        return hotel;
    }
    public Hotel update(String id, HotelRequest request){
        Hotel h=getById(id);
        h.setName(request.getName());
        h.setLocation(request.getLocation());
        h.setDescription(request.getDescription());
        h.setAmenities(request.getAmenities());
        Hotel hotel = hotelRepository.save(h);
        log.info("Hotel updated: {}", hotel.getId());
        return hotel;
    }
    public void delete(String id){
        Hotel hotel = getById(id);
        hotelRepository.delete(hotel);
        log.info("Hotel deleted: {}", id);
    }
}
