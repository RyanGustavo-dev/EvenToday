package com.dev.evenToday.catalog.api.dto;

import jakarta.validation.constraints.NotBlank;

public record VenueUpdate(
        String number,
        String zipCode,
        String name,
        String street,
        String neighborhood,
        String city,
        String state
) {

}
