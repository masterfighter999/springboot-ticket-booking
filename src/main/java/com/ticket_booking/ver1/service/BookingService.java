package com.ticket_booking.ver1.service;

import com.ticket_booking.ver1.dto.BookingRequest;
import com.ticket_booking.ver1.model.Booking;
import com.ticket_booking.ver1.repository.BookingRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingService {

    private final BookingRepository bookingRepository;
    private static final String SERVICE_NAME = "paymentService";

    @Transactional
    @CircuitBreaker(name = SERVICE_NAME, fallbackMethod = "fallbackForBooking")
    public Booking createBooking(BookingRequest request, String userId) {
        log.info("Initiating booking for user: {}", userId);

        Booking booking = Booking.builder()
                .userId(userId)
                // NOW VALID: request.getEventId() returns Long, which matches .eventId(Long)
                .eventId(request.getEventId()) 
                .seatNumber(request.getSeatNumber())
                .amount(request.getAmount())
                .status(Booking.BookingStatus.PENDING)
                .bookingDate(LocalDateTime.now())
                .build();
        
        Booking savedBooking = bookingRepository.save(booking);
        log.info("Booking saved locally. ID: {}", savedBooking.getId());
        return savedBooking;
    }

    public Booking fallbackForBooking(BookingRequest request, String userId, Throwable t) {
        log.error("Resilience4j Circuit Breaker triggered: {}", t.getMessage());
        return Booking.builder()
                .userId(userId)
                .status(Booking.BookingStatus.FAILED)
                .eventId(request.getEventId())
                .seatNumber("N/A")
                .build();
    }

    public List<Booking> getUserBookings(String userId) {
        return bookingRepository.findByUserIdOrderByBookingDateDesc(userId);
    }
}