package com.dev.evenToday.catalog.api.dto;

import com.dev.evenToday.catalog.domain.model.Event;
import com.dev.evenToday.catalog.domain.enums.StatusEvent;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record EventWithTicketTypesResponse(
        UUID id,
        String name,
        Instant eventDate,
        String description,
        Integer capacity,
        VenueResponse venueResponse,
        StatusEvent statusEvent,
        List<TicketTypeResponse> ticketTypes
) {
    public static EventWithTicketTypesResponse fromModel(
            UUID id,
            String name,
            Instant eventDate,
            String description,
            Integer capacity,
            VenueResponse venueResponse,
            StatusEvent statusEvent,
            List<TicketTypeResponse> ticketTypes
    ) {
        return new EventWithTicketTypesResponse(
                id,
                name,
                eventDate,
                description,
                capacity,
                venueResponse,
                statusEvent,
                ticketTypes
        );
    }

    public static List<EventWithTicketTypesResponse> fromModel(List<Event> events) {
        return events.stream()
                .map(event -> new EventWithTicketTypesResponse(
                        event.getId(),
                        event.getName(),
                        event.getEventDate(),
                        event.getDescription(),
                        event.getCapacity(),
                        VenueResponse.from(event.getVenue()),
                        event.getStatusEvent(),
                        event.getTicketTypes().stream()
                                .map(TicketTypeResponse::fromModel)
                                .toList()
                ))
                .toList();
    }
}
