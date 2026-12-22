package com.dev.evenToday.catalog.api.dto;

import com.dev.evenToday.catalog.domain.model.TicketType;

import java.math.BigDecimal;
import java.util.UUID;

public record TipoIngressoResponse(
        UUID id,
        BigDecimal valor,
        String modalidade,
        String tipoIngressos
        )
{
    public static TipoIngressoResponse fromModel(TicketType ticketType) {
        return new TipoIngressoResponse(
                ticketType.getId(),
                ticketType.getValor(),
                ticketType.getModalidade(),
                ticketType.getTipoIngresso()
        );
    }
}

