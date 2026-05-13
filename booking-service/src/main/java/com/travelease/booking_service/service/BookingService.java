package com.travelease.booking_service.service;

import com.travelease.booking_service.dto.BookingRequestDto;
import com.travelease.booking_service.dto.BookingResponseDto;
import com.travelease.booking_service.dto.UserDto;
import com.travelease.booking_service.entity.Booking;
import com.travelease.booking_service.exception.ResourceNotFoundException;
import com.travelease.booking_service.repository.BookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RestTemplate restTemplate;

    public BookingService(BookingRepository bookingRepository, RestTemplate restTemplate) {
        this.bookingRepository = bookingRepository;
        this.restTemplate = restTemplate;
    }

    //  CREATE BOOKING (User + Recommendation Integration)
    public BookingResponseDto createBooking(BookingRequestDto request) {

        // 🔹 STEP 1: Call USER SERVICE via Eureka
        String userUrl = "http://USER-SERVICE/users/" + request.getUserId();

        UserDto user;

        try {
            user = restTemplate.getForObject(userUrl, UserDto.class);
        } catch (Exception e) {
            throw new ResourceNotFoundException("User not found with id: " + request.getUserId());
        }

        if (user == null) {
            throw new ResourceNotFoundException("User Service not reachable or user not found");
        }

        // 🔹 STEP 2: Call RECOMMENDATION SERVICE
        String recommendationUrl = "http://RECOMMENDATION-SERVICE/recommend/" + request.getDestination();

        String recommendation;

        try {
            recommendation = restTemplate.getForObject(recommendationUrl, String.class);
        } catch (Exception e) {
            recommendation = "No recommendations available";
        }

        // 🔹 STEP 3: Save booking in DB
        Booking booking = new Booking(
                request.getUserId(),
                request.getDestination(),
                request.getBookingType(),
                request.getPrice(),
                request.getBookingDate()
        );

        Booking saved = bookingRepository.save(booking);

        // 🔹 STEP 4: Return response with recommendation
        return new BookingResponseDto(
                saved.getId(),
                saved.getUserId(),
                saved.getDestination(),
                saved.getBookingType(),
                saved.getPrice(),
                saved.getBookingDate(),
                recommendation
        );
    }

    // ✅ GET BOOKINGS BY USER
    public List<BookingResponseDto> getUserBookings(Long userId) {
        return bookingRepository.findByUserId(userId)
                .stream()
                .map(b -> new BookingResponseDto(
                        b.getId(),
                        b.getUserId(),
                        b.getDestination(),
                        b.getBookingType(),
                        b.getPrice(),
                        b.getBookingDate(),
                        null // recommendation not needed here
                ))
                .collect(Collectors.toList());
    }

    //DELETE BOOKING
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}