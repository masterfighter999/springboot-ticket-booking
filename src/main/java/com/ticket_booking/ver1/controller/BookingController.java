package com.ticket_booking.ver1.controller;

import com.ticket_booking.ver1.dto.BookingRequest;
import com.ticket_booking.ver1.model.Booking;
import com.ticket_booking.ver1.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    // Create Booking (POST)
    @PostMapping
    public ResponseEntity<Booking> bookTicket(
            @RequestBody BookingRequest request,
            @AuthenticationPrincipal Jwt principal) {
        
        String userId = principal.getSubject();
        Booking booking = bookingService.createBooking(request, userId);
        
        if (booking.getStatus() == Booking.BookingStatus.FAILED) {
            return ResponseEntity.status(503).body(booking);
        }
        return ResponseEntity.ok(booking);
    }

    // Get My Bookings (GET) - Added back to fix the 405 Method Not Supported error
    @GetMapping
    public ResponseEntity<List<Booking>> getMyBookings(@AuthenticationPrincipal Jwt principal) {
        String userId = principal.getSubject();
        return ResponseEntity.ok(bookingService.getUserBookings(userId));
    }
}