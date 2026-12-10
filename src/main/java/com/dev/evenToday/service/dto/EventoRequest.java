package com.dev.evenToday.service.dto;

import java.util.UUID;

public record EventoRequest(
       String descricao,
       Integer capacidade,
       UUID localId,
       String statusEvento
)

{}
