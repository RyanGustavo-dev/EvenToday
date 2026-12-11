package com.dev.evenToday.service.dto;

import com.dev.evenToday.model.IngressosModel;
import com.dev.evenToday.model.enums.TipoIngressos;

import java.util.List;
import java.util.UUID;

public record IngressosWithEventoResponse(
        UUID id,
        Double valor,
        String modalidade,
        TipoIngressos tipoIngressos,
        EventoResponse eventoResponse
) {
    public static IngressosWithEventoResponse fromModel(IngressosModel ingressosModel) {
        return new IngressosWithEventoResponse(
                ingressosModel.getId(),
                ingressosModel.getValor(),
                ingressosModel.getModalidade(),
                ingressosModel.getTipoIngresso(),
                EventoResponse.fromModel(ingressosModel.getEvento())
        );
    }

    public static List<IngressosWithEventoResponse> fromList(List<IngressosModel> ingressosModels) {
        return ingressosModels.stream().map(IngressosWithEventoResponse::fromModel).toList();
    }
}
