package com.dev.evenToday.service;

import com.dev.evenToday.model.EventoModel;
import com.dev.evenToday.model.enums.StatusEvento;
import com.dev.evenToday.repository.EventoRepository;
import com.dev.evenToday.repository.IngressosRepository;
import com.dev.evenToday.repository.LocalRepository;
import com.dev.evenToday.service.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EventoService {

    private final EventoRepository repository;
    private final LocalRepository localRepository;
    private final IngressosRepository ingressosRepository;

    @Transactional
    public EventoWithIngressosResponse getById(UUID id) {
        return getEventoById(id);
    }

    @Transactional
    public List<EventoWithIngressosResponse> getAlls() {
        return EventoWithIngressosResponse.fromModel(repository.findAll());
    }

    @Transactional
    public EventoResponse updateEvento(UUID id, EventoRequest request) {
        var eventoModel = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));
        eventoModel.setData_evento(request.dataEvento());
        eventoModel.setDescricao(request.descricao());
        eventoModel.setCapacidade(request.capacidade());
        eventoModel.setStatusEvento(StatusEvento.valueOf(request.statusEvento()));
        eventoModel.setLocal(localRepository.findById(request.localId())
                .orElseThrow(() -> new RuntimeException("Local não encontrado")));
        var updatedEvento = repository.save(eventoModel);
        return EventoResponse.fromModel(updatedEvento);
    }

    @Transactional
    public EventoResponse createEvento(EventoRequest request) {
        var eventoModel = new EventoModel();
            eventoModel.setData_evento(request.dataEvento());
        eventoModel.setDescricao(request.descricao());
        eventoModel.setCapacidade(request.capacidade());
        eventoModel.setStatusEvento(StatusEvento.valueOf(request.statusEvento()));
        eventoModel.setLocal(localRepository.findById(request.localId())
                .orElseThrow(() -> new RuntimeException("Local não encontrado")));
        var savedEvento = repository.save(eventoModel);
        return EventoResponse.fromModel(savedEvento);
    }

    @Transactional
    public void deleteEventoById(UUID id) {
        repository.deleteById(id);
    }

    @Transactional
    private EventoWithIngressosResponse getEventoById(UUID id) {
        var eventoModel = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));
        return EventoWithIngressosResponse.fromModel(
                eventoModel.getId(),
                eventoModel.getData_evento(),
                eventoModel.getDescricao(),
                eventoModel.getCapacidade(),
                LocalResponse.from(eventoModel.getLocal()),
                eventoModel.getStatusEvento(),
                eventoModel.getIngressos().stream()
                        .map(IngressoResponse::fromModel)
                        .toList()
        );
    }
}
