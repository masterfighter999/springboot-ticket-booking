package com.ticket_booking.ver1.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class BookingRequest {
    private Long eventId; 
    private String seatNumber;
    private BigDecimal amount;
}