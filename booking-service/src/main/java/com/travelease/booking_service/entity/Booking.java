package com.travelease.booking_service.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String destination;
    private String bookingType;
    private double price;

    private LocalDateTime bookingDate;

    // Constructor
    public Booking() {}

    public Booking(Long userId, String destination, String bookingType, double price, LocalDateTime bookingDate) {
        this.userId = userId;
        this.destination = destination;
        this.bookingType = bookingType;
        this.price = price;
        this.bookingDate = bookingDate;
    }

    // ✅ Getters
    public Long getId() { return id; }

    public Long getUserId() { return userId; }

    public String getDestination() { return destination; }

    public String getBookingType() { return bookingType; }

    public double getPrice() { return price; }

    public LocalDateTime getBookingDate() { 
        return bookingDate;
    }
}