package com.hotel.Hotel_Booking_App.controller;

import com.hotel.Hotel_Booking_App.dto.room.RoomAvailabilityResponse;
import com.hotel.Hotel_Booking_App.dto.room.RoomRequest;
import com.hotel.Hotel_Booking_App.model.Room;
import com.hotel.Hotel_Booking_App.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/rooms")
@RequiredArgsConstructor
public class RoomController {
    private final RoomService roomService;
    @GetMapping("/hotel/{hotelId}")
    public List<RoomAvailabilityResponse> getByHotel(
            @PathVariable String hotelId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkIn,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOut){
        return roomService.getByHotel(hotelId, checkIn, checkOut);
    }
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Room create(@Valid @RequestBody RoomRequest request){ return roomService.create(request); }
}
