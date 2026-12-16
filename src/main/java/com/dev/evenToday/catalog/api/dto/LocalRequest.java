package com.dev.evenToday.catalog.api.dto;

import jakarta.validation.constraints.NotBlank;

public record LocalRequest (
        @NotBlank(message = "Número não pode ser nulo!")
        String numero,
        @NotBlank(message = "CEP não pode ser nulo!")
        String cep,
        @NotBlank(message = "Nome não pode ser nulo!")
        String nome,
        @NotBlank(message = "Logradouro não pode ser nulo!")
        String logradouro,
        @NotBlank(message = "Bairro não pode ser nulo!")
        String bairro,
        @NotBlank(message = "Cidade não pode ser nula!")
        String cidade,
        @NotBlank(message = "Estado não pode ser nulo!")
        String estado
) {
}
