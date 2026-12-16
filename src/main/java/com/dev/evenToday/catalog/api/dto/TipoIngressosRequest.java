package com.dev.evenToday.catalog.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record TipoIngressosRequest(
        @NotNull(message = "Valor não pode ser nulo!")
        BigDecimal valor,
        @NotBlank(message = "Modalidade não pode ser nula!")
        String modalidade,
        @NotBlank(message = "Tipo de ingresso não pode ser nulo!")
        String tipoIngressos,
        @NotNull(message = "Id do evento não pode ser nulo!")
        UUID eventoId
) {
}
