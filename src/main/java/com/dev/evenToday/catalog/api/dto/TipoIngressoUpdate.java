package com.dev.evenToday.catalog.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record TipoIngressoUpdate(
        BigDecimal valor,
        String modalidade,
        String tipoIngressos,
        UUID eventoId
) {
}
