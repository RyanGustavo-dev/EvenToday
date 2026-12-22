package com.dev.evenToday.catalog.api.dto;


import java.time.Instant;
import java.util.UUID;

public record EventUpdate(
        String nome,
        String descricao,
        Integer capacidade,
        Instant data_evento,
        UUID localId
){
}
