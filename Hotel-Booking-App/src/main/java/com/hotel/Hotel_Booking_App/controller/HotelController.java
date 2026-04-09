package com.hotel.Hotel_Booking_App.controller;

import com.hotel.Hotel_Booking_App.dto.hotel.HotelRequest;
import com.hotel.Hotel_Booking_App.model.Hotel;
import com.hotel.Hotel_Booking_App.service.HotelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelController {
    private final HotelService hotelService;
    @GetMapping
    public List<Hotel> getHotels(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkIn,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOut){
        return hotelService.getHotels(location, checkIn, checkOut);
    }
    @GetMapping("/{id}")
    public Hotel getById(@PathVariable String id){ return hotelService.getById(id); }
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Hotel create(@Valid @RequestBody HotelRequest req){ return hotelService.create(req); }
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Hotel update(@PathVariable String id, @Valid @RequestBody HotelRequest req){ return hotelService.update(id, req); }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable String id){ hotelService.delete(id); }
}
