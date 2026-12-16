package com.dev.evenToday.catalog.api.dto;

import com.dev.evenToday.catalog.domain.model.TipoIngressos;

import java.math.BigDecimal;
import java.util.UUID;

public record TipoIngressoResponse(
        UUID id,
        BigDecimal valor,
        String modalidade,
        String tipoIngressos
        )
{
    public static TipoIngressoResponse fromModel(TipoIngressos tipoIngressos) {
        return new TipoIngressoResponse(
                tipoIngressos.getId(),
                tipoIngressos.getValor(),
                tipoIngressos.getModalidade(),
                tipoIngressos.getTipoIngresso()
        );
    }
}

