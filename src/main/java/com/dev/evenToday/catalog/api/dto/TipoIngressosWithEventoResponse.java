package com.dev.evenToday.catalog.api.dto;

import com.dev.evenToday.catalog.domain.model.TipoIngressos;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record TipoIngressosWithEventoResponse(
        UUID id,
        BigDecimal valor,
        String modalidade,
        String tipoIngressos,
        EventoResponse eventoResponse
) {
    public static TipoIngressosWithEventoResponse fromModel(TipoIngressos tipoIngressos) {
        return new TipoIngressosWithEventoResponse(
                tipoIngressos.getId(),
                tipoIngressos.getValor(),
                tipoIngressos.getModalidade(),
                tipoIngressos.getTipoIngresso(),
                EventoResponse.fromModel(tipoIngressos.getEvento())
        );
    }

    public static List<TipoIngressosWithEventoResponse> fromList(List<TipoIngressos> tipoIngressos) {
        return tipoIngressos.stream().map(TipoIngressosWithEventoResponse::fromModel).toList();
    }
}
