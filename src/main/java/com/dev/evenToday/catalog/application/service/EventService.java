package com.dev.evenToday.catalog.application.service;

import com.dev.evenToday.catalog.api.dto.*;
import com.dev.evenToday.catalog.application.service.mapper.EventoMapper;
import com.dev.evenToday.catalog.domain.model.Eventos;
import com.dev.evenToday.catalog.domain.enums.StatusEvent;
import com.dev.evenToday.catalog.domain.repository.EventRepository;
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
public class EventService {

    private final EventRepository repository;
    private final LocalRepository localRepository;
    private final EventoMapper eventoMapper;

    @Transactional
    public EventWithIngressosResponse getById(UUID id) {
        return getEventById(id);
    }

    @Transactional
    public List<EventWithIngressosResponse> getEvents() {
        return EventWithIngressosResponse.fromModel(repository.findAll());
    }

    @Transactional
    public EventResponse updateEvent(UUID id, EventUpdate request) {
        var eventoModel = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        var local = localRepository.findById(request.localId())
                .orElseThrow(() -> new ResourceNotFoundException("Local not found"));


        eventoMapper.updateEntity(request, eventoModel);
        eventoModel.setLocal(local);
        return EventResponse.fromModel(eventoModel);
    }

    @Transactional
    public EventResponse createEvent(EventRequest request) {
        var eventoModel = new Eventos();
        eventoModel.setNome(request.nome());
        eventoModel.setData_evento(request.dataEvento());
        eventoModel.setDescricao(request.descricao());
        eventoModel.setCapacidade(request.capacidade());
        eventoModel.setLocal(localRepository.findById(request.localId())
                .orElseThrow(() -> new ResourceNotFoundException("Local not found")));
        var savedEvento = repository.save(eventoModel);
        return EventResponse.fromModel(savedEvento);
    }

    @Transactional
    public ResponseEntity<String> deleteEventById(UUID id) {
        var eventoModel = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento not found"));
        repository.delete(eventoModel);
        return ResponseEntity.ok("Event deleted successfully");
    }

    @Transactional
    private EventWithIngressosResponse getEventById(UUID id) {
        var eventoModel = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento not found"));
        return EventWithIngressosResponse.fromModel(
                eventoModel.getId(),
                eventoModel.getNome(),
                eventoModel.getData_evento(),
                eventoModel.getDescricao(),
                eventoModel.getCapacidade(),
                LocalResponse.from(eventoModel.getLocal()),
                eventoModel.getStatusEvent(),
                eventoModel.getIngressos().stream()
                        .map(TipoIngressoResponse::fromModel)
                        .toList()
        );
    }

    @Transactional
    public EventResponse publicEvent(UUID id){
        return alterStatus(id, StatusEvent.DISPONIVEL);
    }

    @Transactional
    public EventResponse cancelEvent(UUID id){
        return alterStatus(id, StatusEvent.CANCELADO);
    }

    @Transactional
    public EventResponse endEvent(UUID id){
        return alterStatus(id, StatusEvent.FINALIZADO);
    }


    @Transactional
    public EventResponse alterStatus(UUID id, StatusEvent statusEvent){
        var eventoModel = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento not found"));
        eventoModel.setStatusEvent(statusEvent);
        return EventResponse.fromModel(eventoModel);
    }
}
