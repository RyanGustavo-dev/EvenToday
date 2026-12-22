package com.dev.evenToday.catalog.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record TicketTypeUpdate(
        BigDecimal price,
        String modality,
        String category,
        UUID eventId
) {
}
