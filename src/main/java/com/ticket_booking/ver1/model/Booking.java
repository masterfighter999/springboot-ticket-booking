package com.ticket_booking.ver1.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "event_id", nullable = false)
    private Long eventId; // Must be Long to match BIGINT in DB

    @Column(name = "seat_number", nullable = false)
    private String seatNumber;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    private BigDecimal amount;

    @Column(name = "booking_date")
    private LocalDateTime bookingDate;

    @Version
    private Integer version;

    public enum BookingStatus {
        PENDING, CONFIRMED, CANCELLED, FAILED
    }
}