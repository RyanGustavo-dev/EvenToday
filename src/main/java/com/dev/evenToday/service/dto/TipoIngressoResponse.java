package com.dev.evenToday.service.dto;

import com.dev.evenToday.model.TipoIngressosModel;

import java.util.UUID;

public record TipoIngressoResponse(
        UUID id,
        Double valor,
        String modalidade,
        String tipoIngressos
        )
{
    public static TipoIngressoResponse fromModel(TipoIngressosModel tipoIngressosModel) {
        return new TipoIngressoResponse(
                tipoIngressosModel.getId(),
                tipoIngressosModel.getValor(),
                tipoIngressosModel.getModalidade(),
                tipoIngressosModel.getTipoIngresso()
        );
    }
}

