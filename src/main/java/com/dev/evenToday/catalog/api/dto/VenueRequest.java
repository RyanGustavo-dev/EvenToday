package com.dev.evenToday.catalog.api.dto;

import jakarta.validation.constraints.NotBlank;

public record VenueRequest (
        @NotBlank(message = "Número não pode ser nulo!")
        String number,
        @NotBlank(message = "CEP não pode ser nulo!")
        String zipCode,
        @NotBlank(message = "Nome não pode ser nulo!")
        String name,
        @NotBlank(message = "Logradouro não pode ser nulo!")
        String street,
        @NotBlank(message = "Bairro não pode ser nulo!")
        String neighborhood,
        @NotBlank(message = "Cidade não pode ser nula!")
        String city,
        @NotBlank(message = "Estado não pode ser nulo!")
        String state
) {
}
