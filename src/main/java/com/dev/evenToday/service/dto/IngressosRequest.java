package com.dev.evenToday.service.dto;

import java.util.UUID;

public record IngressosRequest(
        Double valor,
        String modalidade,
        String tipoIngressos,
        UUID eventoId
) {
}
