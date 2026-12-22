package com.dev.evenToday.catalog.api.dto;

import com.dev.evenToday.catalog.domain.model.Eventos;
import com.dev.evenToday.catalog.domain.enums.StatusEvent;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record EventResponse(
        UUID id,
        String nome,
        Instant data_evento,
        String descricao,
        Integer capacidade,
        LocalResponse localResponse,
        StatusEvent statusEvent
) {
    public static EventResponse fromModel(Eventos eventos) {
        return new EventResponse(
                eventos.getId(),
                eventos.getNome(),
                eventos.getData_evento(),
                eventos.getDescricao(),
                eventos.getCapacidade(),
                LocalResponse.from(eventos.getLocal()),
                eventos.getStatusEvent()
        );
    }

    public static List<EventResponse> fromList(List<Eventos> eventos) {
        return eventos.stream()
                .map(EventResponse::fromModel)
                .toList();
    }
}
