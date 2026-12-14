package com.dev.evenToday.service.dto;

import com.dev.evenToday.model.IngressosModel;

import java.util.UUID;

public record IngressoResponse(
        UUID id,
        Double valor,
        String modalidade,
        String tipoIngressos
        )
{
    public static IngressoResponse fromModel(IngressosModel ingressosModel) {
        return new IngressoResponse(
                ingressosModel.getId(),
                ingressosModel.getValor(),
                ingressosModel.getModalidade(),
                ingressosModel.getTipoIngresso()
        );
    }
}

