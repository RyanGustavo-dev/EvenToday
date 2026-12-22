package com.dev.evenToday.catalog.api.dto;

import com.dev.evenToday.catalog.domain.model.Venue;

import java.util.List;
import java.util.UUID;

public record VenueResponse(
        UUID id,
        String name,
        String street,
        String neighborhood,
        String city,
        String state,
        String number,
        String zipCode
        ) {

    public static VenueResponse from(Venue venue) {
        return new VenueResponse(
                venue.getId(),
                venue.getName(),
                venue.getStreet(),
                venue.getNeighborhood(),
                venue.getCity(),
                venue.getState(),
                venue.getNumber(),
                venue.getZipCode()
        );
    }

    public static List<VenueResponse> fromList(List<Venue> venues) {
        return venues.stream().map(VenueResponse::from).toList();
    }
}
