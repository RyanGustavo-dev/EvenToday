package com.dev.evenToday.catalog.api.dto;

import com.dev.evenToday.catalog.domain.model.TicketType;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record TicketTypeWithEventResponse(
        UUID id,
        BigDecimal price,
        String modality,
        String category,
        EventResponse eventResponse
) {
    public static TicketTypeWithEventResponse fromModel(TicketType ticketType) {
        return new TicketTypeWithEventResponse(
                ticketType.getId(),
                ticketType.getPrice(),
                ticketType.getModality(),
                ticketType.getCategory(),
                EventResponse.fromModel(ticketType.getEvent())
        );
    }

    public static List<TicketTypeWithEventResponse> fromList(List<TicketType> ticketTypes) {
        return ticketTypes.stream().map(TicketTypeWithEventResponse::fromModel).toList();
    }
}
