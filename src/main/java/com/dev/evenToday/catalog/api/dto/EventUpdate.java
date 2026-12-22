package com.dev.evenToday.catalog.api.dto;


import java.time.Instant;
import java.util.UUID;

public record EventUpdate(
        String name,
        String description,
        Integer capacity,
        Instant eventDate,
        UUID venueId
){
}
