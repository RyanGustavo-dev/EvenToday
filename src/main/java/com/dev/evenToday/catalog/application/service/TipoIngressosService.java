package com.dev.evenToday.catalog.application.service;

import com.dev.evenToday.catalog.api.dto.TipoIngressoUpdate;
import com.dev.evenToday.catalog.application.service.mapper.TipoIngressosMapper;
import com.dev.evenToday.catalog.domain.model.TipoIngressos;
import com.dev.evenToday.catalog.domain.repository.EventoRepository;
import com.dev.evenToday.catalog.domain.repository.TipoIngressosRepository;
import com.dev.evenToday.catalog.api.dto.TipoIngressosRequest;
import com.dev.evenToday.catalog.api.dto.TipoIngressosWithEventoResponse;
import com.dev.evenToday.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TipoIngressosService {

    private final TipoIngressosRepository repository;
    private final EventoRepository eventoRepository;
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
                .orElseThrow(() -> new ResourceNotFoundException("Ingresso não encontrado"));

        var evento = eventoRepository.findById(req.eventoId())
                .orElseThrow(() -> new ResourceNotFoundException("Evento não encontrado"));


        mapper.updateEntity(req, ingressosModel);
        ingressosModel.setEvento(evento);
        return TipoIngressosWithEventoResponse.fromModel(ingressosModel);
    }


    @Transactional
    public TipoIngressosWithEventoResponse create(TipoIngressosRequest req){
        var ingressosModel = new TipoIngressos();
        ingressosModel.setValor(req.valor());
        ingressosModel.setModalidade(req.modalidade());
        ingressosModel.setTipoIngresso(req.tipoIngressos());
        ingressosModel.setEvento(eventoRepository.findById(req.eventoId())
                .orElseThrow(() -> new ResourceNotFoundException("Ingresso não encontrado")));
        var savedIngresso = repository.save(ingressosModel);
        return TipoIngressosWithEventoResponse.fromModel(savedIngresso);
    }

    @Transactional
    public ResponseEntity<String> deleteIngressosById(UUID id) {
        var ingressosModel = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ingresso não encontrado"));
        repository.delete(ingressosModel);
        return ResponseEntity.ok("Ingresso deletado com sucesso");
    }

    @Transactional
    private TipoIngressosWithEventoResponse findId(UUID id) {
        var ingressosModel = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ingresso não encontrado"));
        return TipoIngressosWithEventoResponse.fromModel(ingressosModel);
    }
}
