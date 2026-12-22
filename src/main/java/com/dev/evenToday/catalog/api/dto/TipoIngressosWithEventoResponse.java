package com.dev.evenToday.catalog.api.dto;

import com.dev.evenToday.catalog.domain.model.TicketType;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record TipoIngressosWithEventoResponse(
        UUID id,
        BigDecimal valor,
        String modalidade,
        String tipoIngressos,
        EventResponse eventResponse
) {
    public static TipoIngressosWithEventoResponse fromModel(TicketType ticketType) {
        return new TipoIngressosWithEventoResponse(
                ticketType.getId(),
                ticketType.getValor(),
                ticketType.getModalidade(),
                ticketType.getTipoIngresso(),
                EventResponse.fromModel(ticketType.getEvento())
        );
    }

    public static List<TipoIngressosWithEventoResponse> fromList(List<TicketType> tipoIngressos) {
        return tipoIngressos.stream().map(TipoIngressosWithEventoResponse::fromModel).toList();
    }
}
