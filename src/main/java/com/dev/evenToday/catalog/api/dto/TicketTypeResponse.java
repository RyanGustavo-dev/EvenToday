package com.dev.evenToday.catalog.api.dto;

import com.dev.evenToday.catalog.domain.model.TicketType;

import java.math.BigDecimal;
import java.util.UUID;

public record TicketTypeResponse(
        UUID id,
        BigDecimal price,
        String modality,
        String category
        )
{
    public static TicketTypeResponse fromModel(TicketType ticketType) {
        return new TicketTypeResponse(
                ticketType.getId(),
                ticketType.getPrice(),
                ticketType.getModality(),
                ticketType.getCategory()
        );
    }
}

