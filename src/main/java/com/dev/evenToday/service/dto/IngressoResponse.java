package com.dev.evenToday.service.dto;

import com.dev.evenToday.model.IngressosModel;
import com.dev.evenToday.model.enums.TipoIngressos;

import java.util.UUID;

public record IngressoResponse(
        UUID id,
        Double valor,
        String modalidade,
        TipoIngressos tipoIngressos,
        EventoNoIngressosResponse evento
        )
{
    public static IngressoResponse fromModel(IngressosModel ingressosModel) {
        return new IngressoResponse(
                ingressosModel.getId(),
                ingressosModel.getValor(),
                ingressosModel.getModalidade(),
                ingressosModel.getTipoIngressos(),
                EventoNoIngressosResponse.fromModel(ingressosModel.getEvento())
        );
    }
}

