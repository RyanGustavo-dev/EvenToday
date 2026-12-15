package com.dev.evenToday.service.dto;

import com.dev.evenToday.model.EventoModel;
import com.dev.evenToday.model.enums.StatusEvento;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record EventoResponse(
        UUID id,
        String nome,
        Instant data_evento,
        String descricao,
        Integer capacidade,
        LocalResponse localResponse,
        StatusEvento statusEvento
) {
    public static EventoResponse fromModel(EventoModel eventoModel) {
        return new EventoResponse(
                eventoModel.getId(),
                eventoModel.getNome(),
                eventoModel.getData_evento(),
                eventoModel.getDescricao(),
                eventoModel.getCapacidade(),
                LocalResponse.from(eventoModel.getLocal()),
                eventoModel.getStatusEvento()
        );
    }

    public static List<EventoResponse> fromList(List<EventoModel> eventoModels) {
        return eventoModels.stream()
                .map(EventoResponse::fromModel)
                .toList();
    }
}
