package com.dev.evenToday.catalog.application.service;


import com.dev.evenToday.catalog.domain.model.Local;
import com.dev.evenToday.catalog.domain.repository.LocalRepository;
import com.dev.evenToday.catalog.api.dto.LocalRequest;
import com.dev.evenToday.catalog.api.dto.LocalResponse;
import com.dev.evenToday.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LocalService {

    private final LocalRepository repository;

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
    public LocalResponse update(UUID id, LocalRequest req){
        var localModel = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Local não encontrado"));
        localModel.setNome(req.nome());
        localModel.setLogradouro(req.logradouro());
        localModel.setBairro(req.bairro());
        localModel.setCidade(req.cidade());
        localModel.setEstado(req.estado());
        return LocalResponse.from(repository.save(localModel));
    }



    @Transactional
    public void delete(UUID id){
        repository.deleteById(id);
    }

    @Transactional
    private LocalResponse findById(UUID id){
        return LocalResponse.from(repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Local não encontrado")));
    }
}
