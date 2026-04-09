package com.hotel.Hotel_Booking_App.controller;

import com.hotel.Hotel_Booking_App.dto.booking.BookingRequest;
import com.hotel.Hotel_Booking_App.dto.booking.BookingResponse;
import com.hotel.Hotel_Booking_App.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;
    @PostMapping
    public BookingResponse create(@Valid @RequestBody BookingRequest request, Authentication auth){ return bookingService.book(auth.getName(), request); }
    @GetMapping("/user")
    public List<BookingResponse> userBookings(Authentication auth){ return bookingService.getUserBookings(auth.getName()); }
    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public List<BookingResponse> allBookings(){ return bookingService.getAllBookings(); }
    @DeleteMapping("/{id}")
    public void cancel(@PathVariable String id, Authentication auth){ bookingService.cancel(id, auth.getName()); }
}
