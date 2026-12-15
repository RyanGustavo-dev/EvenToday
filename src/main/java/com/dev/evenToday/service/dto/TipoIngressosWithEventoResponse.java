package com.dev.evenToday.service.dto;

import com.dev.evenToday.model.TipoIngressosModel;

import java.util.List;
import java.util.UUID;

public record TipoIngressosWithEventoResponse(
        UUID id,
        Double valor,
        String modalidade,
        String tipoIngressos,
        EventoResponse eventoResponse
) {
    public static TipoIngressosWithEventoResponse fromModel(TipoIngressosModel tipoIngressosModel) {
        return new TipoIngressosWithEventoResponse(
                tipoIngressosModel.getId(),
                tipoIngressosModel.getValor(),
                tipoIngressosModel.getModalidade(),
                tipoIngressosModel.getTipoIngresso(),
                EventoResponse.fromModel(tipoIngressosModel.getEvento())
        );
    }

    public static List<TipoIngressosWithEventoResponse> fromList(List<TipoIngressosModel> tipoIngressosModels) {
        return tipoIngressosModels.stream().map(TipoIngressosWithEventoResponse::fromModel).toList();
    }
}
