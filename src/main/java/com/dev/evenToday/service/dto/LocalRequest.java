package com.dev.evenToday.service.dto;

public record LocalRequest (
        String logradouro,
        String bairro,
        String cidade,
        String estado,
        String statusEvento
) {
}
