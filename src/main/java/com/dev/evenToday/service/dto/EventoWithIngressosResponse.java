package com.dev.evenToday.service.dto;

import com.dev.evenToday.model.EventoModel;
import com.dev.evenToday.model.enums.StatusEvento;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record EventoWithIngressosResponse(
        UUID id,
        Instant dataEvento,
        String descricao,
        Integer capacidade,
        LocalResponse localResponse,
        StatusEvento statusEvento,
        List<IngressoResponse> ingressos
) {
    public static EventoWithIngressosResponse fromModel(
            UUID id,
            Instant dataEvento,
            String descricao,
            Integer capacidade,
            LocalResponse localResponse,
            StatusEvento statusEvento,
            List<IngressoResponse> ingressos
    ) {
        return new EventoWithIngressosResponse(
                id,
                dataEvento,
                descricao,
                capacidade,
                localResponse,
                statusEvento,
                ingressos
        );
    }

    public static List<EventoWithIngressosResponse> fromModel(List<EventoModel> eventoModels) {
        return eventoModels.stream()
                .map(eventoModel -> new EventoWithIngressosResponse(
                        eventoModel.getId(),
                        eventoModel.getData_evento(),
                        eventoModel.getDescricao(),
                        eventoModel.getCapacidade(),
                        LocalResponse.from(eventoModel.getLocal()),
                        eventoModel.getStatusEvento(),
                        eventoModel.getIngressos().stream()
                                .map(IngressoResponse::fromModel)
                                .toList()
                ))
                .toList();
    }
}
