package com.dev.evenToday.catalog.application.service;

import com.dev.evenToday.catalog.api.dto.*;
import com.dev.evenToday.catalog.application.service.mapper.EventoMapper;
import com.dev.evenToday.catalog.domain.model.Eventos;
import com.dev.evenToday.catalog.domain.enums.StatusEvento;
import com.dev.evenToday.catalog.domain.repository.EventoRepository;
import com.dev.evenToday.catalog.domain.repository.LocalRepository;


import com.dev.evenToday.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EventoService {

    private final EventoRepository repository;
    private final LocalRepository localRepository;
    private final EventoMapper eventoMapper;

    @Transactional
    public EventoWithIngressosResponse getById(UUID id) {
        return getEventoById(id);
    }

    @Transactional
    public List<EventoWithIngressosResponse> getAlls() {
        return EventoWithIngressosResponse.fromModel(repository.findAll());
    }

    @Transactional
    public EventoResponse updateEvento(UUID id, EventoUpdate request) {
        var eventoModel = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento não encontrado"));

        var local = localRepository.findById(request.localId())
                .orElseThrow(() -> new ResourceNotFoundException("Local não encontrado"));


        eventoMapper.updateEntity(request, eventoModel);
        eventoModel.setLocal(local);
        return EventoResponse.fromModel(eventoModel);
    }

    @Transactional
    public EventoResponse createEvento(EventoRequest request) {
        var eventoModel = new Eventos();
        eventoModel.setNome(request.nome());
        eventoModel.setData_evento(request.dataEvento());
        eventoModel.setDescricao(request.descricao());
        eventoModel.setCapacidade(request.capacidade());
        eventoModel.setLocal(localRepository.findById(request.localId())
                .orElseThrow(() -> new ResourceNotFoundException("Local não encontrado")));
        var savedEvento = repository.save(eventoModel);
        return EventoResponse.fromModel(savedEvento);
    }

    @Transactional
    public ResponseEntity<String> deleteEventoById(UUID id) {
        var eventoModel = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento não encontrado"));
        repository.delete(eventoModel);
        return ResponseEntity.ok("Evento deletado com sucesso");
    }

    @Transactional
    private EventoWithIngressosResponse getEventoById(UUID id) {
        var eventoModel = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento não encontrado"));
        return EventoWithIngressosResponse.fromModel(
                eventoModel.getId(),
                eventoModel.getNome(),
                eventoModel.getData_evento(),
                eventoModel.getDescricao(),
                eventoModel.getCapacidade(),
                LocalResponse.from(eventoModel.getLocal()),
                eventoModel.getStatusEvento(),
                eventoModel.getIngressos().stream()
                        .map(TipoIngressoResponse::fromModel)
                        .toList()
        );
    }

    @Transactional
    public EventoResponse publicEvent(UUID id){
        return alterStatus(id, StatusEvento.DISPONIVEL);
    }

    @Transactional
    public EventoResponse cancelEvent(UUID id){
        return alterStatus(id, StatusEvento.CANCELADO);
    }

    @Transactional
    public EventoResponse endEvent(UUID id){
        return alterStatus(id, StatusEvento.FINALIZADO);
    }


    @Transactional
    public EventoResponse alterStatus(UUID id, StatusEvento statusEvento){
        var eventoModel = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento não encontrado"));
        eventoModel.setStatusEvento(statusEvento);
        return EventoResponse.fromModel(eventoModel);
    }
}
