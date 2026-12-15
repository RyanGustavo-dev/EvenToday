package com.dev.evenToday.catalog.api.dto;


import java.time.Instant;
import java.util.UUID;

public record EventoUpdate (
        String nome,
        String descricao,
        Integer capacidade,
        Instant data_evento,
        String statusEvento,
        UUID localId
){
}
