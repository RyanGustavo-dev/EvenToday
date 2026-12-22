package com.dev.evenToday.catalog.api.dto;

import com.dev.evenToday.catalog.domain.model.Event;
import com.dev.evenToday.catalog.domain.enums.StatusEvent;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record EventResponse(
        UUID id,
        String name,
        Instant eventDate,
        String description,
        Integer capacity,
        VenueResponse venueResponse,
        StatusEvent statusEvent
) {
    public static EventResponse fromModel(Event event) {
        return new EventResponse(
                event.getId(),
                event.getName(),
                event.getEventDate(),
                event.getDescription(),
                event.getCapacity(),
                VenueResponse.from(event.getVenue()),
                event.getStatusEvent()
        );
    }

    public static List<EventResponse> fromList(List<Event> events) {
        return events.stream()
                .map(EventResponse::fromModel)
                .toList();
    }
}
