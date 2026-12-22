package com.dev.evenToday.catalog.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record TicketTypeRequest(
        @NotNull(message = "Valor não pode ser nulo!")
        BigDecimal price,
        @NotBlank(message = "Modalidade não pode ser nula!")
        String modality,
        @NotBlank(message = "Tipo de ingresso não pode ser nulo!")
        String category,
        @NotNull(message = "Id do evento não pode ser nulo!")
        UUID eventId
) {
}
