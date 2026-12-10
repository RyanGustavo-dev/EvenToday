package com.dev.evenToday.service.dto;

import com.dev.evenToday.model.enums.StatusEvento;

import java.util.List;
import java.util.UUID;

public record EventoNoIngressosResponse(
        UUID id,
        String descricao,
        Integer capacidade,
        LocalResponse localResponse,
        StatusEvento statusEvento
) {
    public static EventoNoIngressosResponse fromModel(com.dev.evenToday.model.EventoModel eventoModel) {
        return new EventoNoIngressosResponse(
                eventoModel.getId(),
                eventoModel.getDescricao(),
                eventoModel.getCapacidade(),
                LocalResponse.from(eventoModel.getLocal()),
                eventoModel.getStatusEvento()
        );
    }

    public static List<EventoNoIngressosResponse> fromList(List<com.dev.evenToday.model.EventoModel> eventoModels) {
        return eventoModels.stream().map(EventoNoIngressosResponse::fromModel).toList();
    }
}
