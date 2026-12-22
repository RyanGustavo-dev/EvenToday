package com.dev.evenToday.catalog.application.service;

import com.dev.evenToday.catalog.api.dto.TipoIngressoUpdate;
import com.dev.evenToday.catalog.application.service.mapper.TipoIngressosMapper;
import com.dev.evenToday.catalog.domain.model.TicketType;
import com.dev.evenToday.catalog.domain.repository.EventRepository;
import com.dev.evenToday.catalog.domain.repository.TicketTypeRepository;
import com.dev.evenToday.catalog.api.dto.TipoIngressosRequest;
import com.dev.evenToday.catalog.api.dto.TipoIngressosWithEventoResponse;
import com.dev.evenToday.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TicketTypeService {

    private final TicketTypeRepository repository;
    private final EventRepository eventRepository;
    private final TipoIngressosMapper mapper;


    @Transactional
    public TipoIngressosWithEventoResponse getById(UUID id) {
        return findId(id);
    }

    @Transactional
    public List<TipoIngressosWithEventoResponse> getAlls() {
        return TipoIngressosWithEventoResponse.fromList(repository.findAll());
    }

    @Transactional
    public TipoIngressosWithEventoResponse updateIngresso(UUID id, TipoIngressoUpdate req) {
        var ingressosModel = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ingresso not found"));

        var evento = eventRepository.findById(req.eventoId())
                .orElseThrow(() -> new ResourceNotFoundException("Evento not found"));


        mapper.updateEntity(req, ingressosModel);
        ingressosModel.setEvento(evento);
        return TipoIngressosWithEventoResponse.fromModel(ingressosModel);
    }


    @Transactional
    public TipoIngressosWithEventoResponse create(TipoIngressosRequest req){
        var ingressosModel = new TicketType();
        ingressosModel.setValor(req.valor());
        ingressosModel.setModalidade(req.modalidade());
        ingressosModel.setTipoIngresso(req.tipoIngressos());
        ingressosModel.setEvento(eventRepository.findById(req.eventoId())
                .orElseThrow(() -> new ResourceNotFoundException("Ingresso not found")));
        var savedIngresso = repository.save(ingressosModel);
        return TipoIngressosWithEventoResponse.fromModel(savedIngresso);
    }

    @Transactional
    public ResponseEntity<String> deleteIngressosById(UUID id) {
        var ingressosModel = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ingresso not found"));
        repository.delete(ingressosModel);
        return ResponseEntity.ok("TicketType deleted sucessfully");
    }

    @Transactional
    private TipoIngressosWithEventoResponse findId(UUID id) {
        var ingressosModel = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ingresso not found"));
        return TipoIngressosWithEventoResponse.fromModel(ingressosModel);
    }
}
