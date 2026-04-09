package com.hotel.Hotel_Booking_App.service;

import com.hotel.Hotel_Booking_App.dto.booking.*;
import com.hotel.Hotel_Booking_App.exception.*;
import com.hotel.Hotel_Booking_App.model.*;
import com.hotel.Hotel_Booking_App.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingService {
    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;

    public BookingResponse book(String email, BookingRequest request){
        if(!request.getCheckIn().isBefore(request.getCheckOut())) throw new BookingConflictException("Check-out must be after check-in");
        User user=userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Room room=roomRepository.findById(request.getRoomId()).orElseThrow(() -> new ResourceNotFoundException("Room not found"));
        int totalUnits = room.getTotalUnits() == null ? 1 : room.getTotalUnits();
        int overlappingBookings = bookingRepository
                .findByRoomIdAndCheckInLessThanAndCheckOutGreaterThanAndStatus(
                        room.getId(), request.getCheckOut(), request.getCheckIn(), BookingStatus.CONFIRMED)
                .size();
        if(overlappingBookings >= totalUnits) throw new BookingConflictException("No rooms available for selected dates");
        long days= ChronoUnit.DAYS.between(request.getCheckIn(), request.getCheckOut());
        BigDecimal total=room.getPrice().multiply(BigDecimal.valueOf(days));
        Booking b=bookingRepository.save(Booking.builder()
                .userId(user.getId())
                .roomId(room.getId())
                .checkIn(request.getCheckIn())
                .checkOut(request.getCheckOut())
                .totalPrice(total)
                .bookingId(UUID.randomUUID().toString())
                .status(BookingStatus.CONFIRMED)
                .build());
        emailService.sendEmail(user.getEmail(),"Booking Confirmation","Booking confirmed: "+b.getBookingId());
        log.info("Booking created {}", b.getBookingId());
        return BookingResponse.builder().id(b.getId()).bookingId(b.getBookingId()).userId(b.getUserId()).roomId(b.getRoomId()).checkIn(b.getCheckIn()).checkOut(b.getCheckOut()).totalPrice(b.getTotalPrice()).status(b.getStatus()).build();
    }

    public List<BookingResponse> getUserBookings(String email){
        User u=userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return bookingRepository.findByUserId(u.getId()).stream().map(b -> BookingResponse.builder().id(b.getId()).bookingId(b.getBookingId()).userId(b.getUserId()).roomId(b.getRoomId()).checkIn(b.getCheckIn()).checkOut(b.getCheckOut()).totalPrice(b.getTotalPrice()).status(b.getStatus()).build()).toList();
    }

    public List<BookingResponse> getAllBookings(){ return bookingRepository.findAll().stream().map(b -> BookingResponse.builder().id(b.getId()).bookingId(b.getBookingId()).userId(b.getUserId()).roomId(b.getRoomId()).checkIn(b.getCheckIn()).checkOut(b.getCheckOut()).totalPrice(b.getTotalPrice()).status(b.getStatus()).build()).toList(); }

    public void cancel(String bookingDbId, String email){
        Booking b=bookingRepository.findById(bookingDbId).orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
        User u=userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if(!b.getUserId().equals(u.getId())) throw new BookingConflictException("You cannot cancel another user's booking");
        b.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(b);
        emailService.sendEmail(u.getEmail(),"Booking Cancelled","Booking cancelled: "+b.getBookingId());
    }
}
