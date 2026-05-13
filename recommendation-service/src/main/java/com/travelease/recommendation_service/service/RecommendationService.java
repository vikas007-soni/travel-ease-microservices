package com.travelease.recommendation_service.service;

import com.travelease.recommendation_service.dto.Booking;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationService {

    @Autowired
    private RestTemplate restTemplate;

    public List<String> getRecommendations(Long userId) {

        // Call Booking Service via API Gateway
        String url = "http://localhost:8083/booking-service/bookings/user/" + userId;

        Booking[] bookings = restTemplate.getForObject(url, Booking[].class);

        if (bookings == null || bookings.length == 0) {
            return List.of("Goa", "Manali"); // default suggestions
        }

        // Count frequency of destinations
        Map<String, Integer> countMap = new HashMap<>();

        for (Booking b : bookings) {
            countMap.put(b.getDestination(),
                    countMap.getOrDefault(b.getDestination(), 0) + 1);
        }

        // Sort & return top 3
        return countMap.entrySet()
                .stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .map(Map.Entry::getKey)
                .limit(3)
                .collect(Collectors.toList());
    }
}
