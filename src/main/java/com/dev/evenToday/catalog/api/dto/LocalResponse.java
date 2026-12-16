package com.dev.evenToday.catalog.api.dto;

import com.dev.evenToday.catalog.domain.model.Local;

import java.util.List;
import java.util.UUID;

public record LocalResponse(
        UUID id,
        String nome,
        String logradouro,
        String bairro,
        String cidade,
        String estado,
        String numero,
        String cep
        ) {

    public static LocalResponse from(Local local) {
        return new LocalResponse(
                local.getId(),
                local.getNome(),
                local.getLogradouro(),
                local.getBairro(),
                local.getCidade(),
                local.getEstado(),
                local.getNumero(),
                local.getCep()
        );
    }

    public static List<LocalResponse> fromList(List<Local> locals) {
        return locals.stream().map(LocalResponse::from).toList();
    }
}
