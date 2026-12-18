package com.dev.evenToday.catalog.api.dto;

import jakarta.validation.constraints.NotBlank;

public record LocalUpdate(
        String numero,
        String cep,
        String nome,
        String logradouro,
        String bairro,
        String cidade,
        String estado
) {

}
