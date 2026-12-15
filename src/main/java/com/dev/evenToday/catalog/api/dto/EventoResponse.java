package com.dev.evenToday.catalog.api.dto;

import com.dev.evenToday.catalog.domain.model.Eventos;
import com.dev.evenToday.catalog.domain.enums.StatusEvento;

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
    public static EventoResponse fromModel(Eventos eventos) {
        return new EventoResponse(
                eventos.getId(),
                eventos.getNome(),
                eventos.getData_evento(),
                eventos.getDescricao(),
                eventos.getCapacidade(),
                LocalResponse.from(eventos.getLocal()),
                eventos.getStatusEvento()
        );
    }

    public static List<EventoResponse> fromList(List<Eventos> eventos) {
        return eventos.stream()
                .map(EventoResponse::fromModel)
                .toList();
    }
}
