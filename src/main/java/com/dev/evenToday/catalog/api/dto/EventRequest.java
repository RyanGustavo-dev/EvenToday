package com.dev.evenToday.catalog.api.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.util.UUID;

public record EventRequest(
        @NotBlank(message = "Nome do evento não pode ser nulo!")
        String name,
       String description,
       @NotNull(message = "Capacidade não pode ser nula!")
       Integer capacity,
       @NotNull(message = "Id do local não pode ser nulo!")
       UUID venueId,
       @NotNull(message = "Data do evento não pode ser nula!")
       @Future(message = "Data do evento deve ser no futuro!")
       Instant eventDate
)

{}
