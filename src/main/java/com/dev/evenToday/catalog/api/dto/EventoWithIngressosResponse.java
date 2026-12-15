package com.dev.evenToday.catalog.api.dto;

import com.dev.evenToday.catalog.domain.model.Eventos;
import com.dev.evenToday.catalog.domain.enums.StatusEvento;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record EventoWithIngressosResponse(
        UUID id,
        String nome,
        Instant dataEvento,
        String descricao,
        Integer capacidade,
        LocalResponse localResponse,
        StatusEvento statusEvento,
        List<TipoIngressoResponse> ingressos
) {
    public static EventoWithIngressosResponse fromModel(
            UUID id,
            String nome,
            Instant dataEvento,
            String descricao,
            Integer capacidade,
            LocalResponse localResponse,
            StatusEvento statusEvento,
            List<TipoIngressoResponse> ingressos
    ) {
        return new EventoWithIngressosResponse(
                id,
                nome,
                dataEvento,
                descricao,
                capacidade,
                localResponse,
                statusEvento,
                ingressos
        );
    }

    public static List<EventoWithIngressosResponse> fromModel(List<Eventos> eventos) {
        return eventos.stream()
                .map(eventoModel -> new EventoWithIngressosResponse(
                        eventoModel.getId(),
                        eventoModel.getNome(),
                        eventoModel.getData_evento(),
                        eventoModel.getDescricao(),
                        eventoModel.getCapacidade(),
                        LocalResponse.from(eventoModel.getLocal()),
                        eventoModel.getStatusEvento(),
                        eventoModel.getIngressos().stream()
                                .map(TipoIngressoResponse::fromModel)
                                .toList()
                ))
                .toList();
    }
}
