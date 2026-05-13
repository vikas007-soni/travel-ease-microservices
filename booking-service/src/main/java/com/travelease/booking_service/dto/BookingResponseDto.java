package com.travelease.booking_service.dto;

import java.time.LocalDateTime;

public class BookingResponseDto {

    private Long id;
    private Long userId;
    private String destination;
    private String bookingType;
    private double price;
    private LocalDateTime bookingDate;

    private String recommendation;

    public BookingResponseDto(Long id, Long userId, String destination,
                              String bookingType, double price,
                              LocalDateTime bookingDate, String recommendation) {
        this.id = id;
        this.userId = userId;
        this.destination = destination;
        this.bookingType = bookingType;
        this.price = price;
        this.bookingDate = bookingDate;
        this.recommendation = recommendation;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getDestination() { return destination; }
    public String getBookingType() { return bookingType; }
    public double getPrice() { return price; }
    public LocalDateTime getBookingDate() { return bookingDate; }

    public String getRecommendation() { return recommendation; }
}