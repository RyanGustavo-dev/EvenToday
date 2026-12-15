package com.dev.evenToday.service;

import com.dev.evenToday.model.TipoIngressosModel;
import com.dev.evenToday.repository.EventoRepository;
import com.dev.evenToday.repository.TipoIngressosRepository;
import com.dev.evenToday.service.dto.TipoIngressosRequest;
import com.dev.evenToday.service.dto.TipoIngressosWithEventoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TipoIngressosService {

    private final TipoIngressosRepository repository;
    private final EventoRepository eventoRepository;


    @Transactional
    public TipoIngressosWithEventoResponse getById(UUID id) {
        return findId(id);
    }

    @Transactional
    public List<TipoIngressosWithEventoResponse> getAlls() {
        return TipoIngressosWithEventoResponse.fromList(repository.findAll());
    }

    @Transactional
    public TipoIngressosWithEventoResponse updateIngresso(UUID id, TipoIngressosRequest req) {
        var ingressosModel = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingresso não encontrado"));
        ingressosModel.setValor(req.valor());
        ingressosModel.setModalidade(req.modalidade());
        ingressosModel.setTipoIngresso(req.tipoIngressos());
        ingressosModel.setEvento(eventoRepository.findById(req.eventoId())
                .orElseThrow(() -> new RuntimeException("Evento não encontrado")));
        var updatedIngresso = repository.save(ingressosModel);
        return TipoIngressosWithEventoResponse.fromModel(updatedIngresso);
    }


    @Transactional
    public TipoIngressosWithEventoResponse create(TipoIngressosRequest req){
        var ingressosModel = new TipoIngressosModel();
        ingressosModel.setValor(req.valor());
        ingressosModel.setModalidade(req.modalidade());
        ingressosModel.setTipoIngresso(req.tipoIngressos());
        ingressosModel.setEvento(eventoRepository.findById(req.eventoId())
                .orElseThrow(() -> new RuntimeException("Evento não encontrado")));
        var savedIngresso = repository.save(ingressosModel);
        return TipoIngressosWithEventoResponse.fromModel(savedIngresso);
    }

    @Transactional
    public void delteIngressosByEventoId(UUID id) {
        repository.deleteById(id);
    }

    @Transactional
    private TipoIngressosWithEventoResponse findId(UUID id) {
        var ingressosModel = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingresso não encontrado"));
        return TipoIngressosWithEventoResponse.fromModel(ingressosModel);
    }
}
