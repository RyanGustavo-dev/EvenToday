package com.dev.evenToday.catalog.api.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.util.UUID;

public record EventoRequest(
        @NotBlank(message = "Nome do evento não pode ser nulo!")
        String nome,
       String descricao,
       @NotNull(message = "Capacidade não pode ser nula!")
       Integer capacidade,
       @NotNull(message = "Id do local não pode ser nulo!")
       UUID localId,
       @NotNull(message = "Data do evento não pode ser nula!")
       @Future(message = "Data do evento deve ser no futuro!")
       Instant dataEvento,
       @NotBlank(message = "Status do evento não pode ser nulo!")
       String statusEvento
)

{}
