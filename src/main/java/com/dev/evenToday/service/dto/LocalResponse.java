package com.dev.evenToday.service.dto;

import com.dev.evenToday.model.LocalModel;

import java.util.List;
import java.util.UUID;

public record LocalResponse(
        UUID id,
        String nome,
        String logradouro,
        String bairro,
        String cidade,
        String estado
        ) {

    public static LocalResponse from(LocalModel localModel) {
        return new LocalResponse(
                localModel.getId(),
                localModel.getNome(),
                localModel.getLogradouro(),
                localModel.getBairro(),
                localModel.getCidade(),
                localModel.getEstado()
        );
    }

    public static List<LocalResponse> fromList(List<LocalModel> localModels) {
        return localModels.stream().map(LocalResponse::from).toList();
    }
}
