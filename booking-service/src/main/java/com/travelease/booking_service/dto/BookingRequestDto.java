package com.travelease.booking_service.dto;

import java.time.LocalDateTime;

public class BookingRequestDto {

    private Long userId;
    private String destination;
    private String bookingType;
    private double price;
    private LocalDateTime bookingDate;

    public Long getUserId() { return userId; }
    public String getDestination() { return destination; }
    public String getBookingType() { return bookingType; }
    public double getPrice() { return price; }
    public LocalDateTime getBookingDate() { return bookingDate; }
}