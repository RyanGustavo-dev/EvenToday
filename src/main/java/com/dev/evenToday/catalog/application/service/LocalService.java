package com.dev.evenToday.catalog.application.service;


import com.dev.evenToday.catalog.api.dto.LocalUpdate;
import com.dev.evenToday.catalog.application.service.mapper.LocalMapper;
import com.dev.evenToday.catalog.domain.model.Local;
import com.dev.evenToday.catalog.domain.repository.LocalRepository;
import com.dev.evenToday.catalog.api.dto.LocalRequest;
import com.dev.evenToday.catalog.api.dto.LocalResponse;
import com.dev.evenToday.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LocalService {

    private final LocalRepository repository;
    private final LocalMapper mapper;

    @Transactional
    public LocalResponse create(LocalRequest req){
        var localModel = new Local();
        localModel.setNome(req.nome());
        localModel.setLogradouro(req.logradouro());
        localModel.setBairro(req.bairro());
        localModel.setCidade(req.cidade());
        localModel.setEstado(req.estado());
        localModel.setNumero(req.numero());
        localModel.setCep(req.cep());
        return LocalResponse.from(repository.save(localModel));
    }

    @Transactional
    public LocalResponse getById(UUID id){
        return findById(id);
    }

    @Transactional
    public List<LocalResponse> getAlls(){
        return LocalResponse.fromList(repository.findAll());
    }

    @Transactional
    public LocalResponse update(UUID id, LocalUpdate req){
        var localModel = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Local não encontrado"));

        mapper.updateEntity(req, localModel);
        return LocalResponse.from(localModel);

    }

    @Transactional
    public ResponseEntity<String> deleteById(UUID id){
        var localModel = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento não encontrado"));
        repository.delete(localModel);
        return ResponseEntity.ok("Local deletado com sucesso");
    }

    @Transactional
    private LocalResponse findById(UUID id){
        return LocalResponse.from(repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Local não encontrado")));
    }
}
