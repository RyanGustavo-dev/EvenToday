package com.dev.evenToday.catalog.api.dto;

import com.dev.evenToday.catalog.domain.model.Eventos;
import com.dev.evenToday.catalog.domain.enums.StatusEvent;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record EventWithIngressosResponse(
        UUID id,
        String nome,
        Instant dataEvento,
        String descricao,
        Integer capacidade,
        LocalResponse localResponse,
        StatusEvent statusEvent,
        List<TipoIngressoResponse> ingressos
) {
    public static EventWithIngressosResponse fromModel(
            UUID id,
            String nome,
            Instant dataEvento,
            String descricao,
            Integer capacidade,
            LocalResponse localResponse,
            StatusEvent statusEvent,
            List<TipoIngressoResponse> ingressos
    ) {
        return new EventWithIngressosResponse(
                id,
                nome,
                dataEvento,
                descricao,
                capacidade,
                localResponse,
                statusEvent,
                ingressos
        );
    }

    public static List<EventWithIngressosResponse> fromModel(List<Eventos> eventos) {
        return eventos.stream()
                .map(eventoModel -> new EventWithIngressosResponse(
                        eventoModel.getId(),
                        eventoModel.getNome(),
                        eventoModel.getData_evento(),
                        eventoModel.getDescricao(),
                        eventoModel.getCapacidade(),
                        LocalResponse.from(eventoModel.getLocal()),
                        eventoModel.getStatusEvent(),
                        eventoModel.getIngressos().stream()
                                .map(TipoIngressoResponse::fromModel)
                                .toList()
                ))
                .toList();
    }
}
