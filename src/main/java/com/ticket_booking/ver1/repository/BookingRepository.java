package com.ticket_booking.ver1.repository;

import com.ticket_booking.ver1.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    // Required for getUserBookings in BookingService
    List<Booking> findByUserIdOrderByBookingDateDesc(String userId);
}