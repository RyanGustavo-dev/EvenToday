package com.dev.evenToday.service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record EventoRequest(
       String descricao,
       @NotNull(message = "Capacidade não pode ser nula!")
       Integer capacidade,
       @NotNull(message = "Id do local não pode ser nulo!")
       UUID localId,
       @NotBlank(message = "Status do evento não pode ser nulo!")
       String statusEvento
)

{}
