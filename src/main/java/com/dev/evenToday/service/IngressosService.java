package com.dev.evenToday.service;

import com.dev.evenToday.model.IngressosModel;
import com.dev.evenToday.model.enums.TipoIngressos;
import com.dev.evenToday.repository.EventoRepository;
import com.dev.evenToday.repository.IngressosRepository;
import com.dev.evenToday.service.dto.IngressosRequest;
import com.dev.evenToday.service.dto.IngressosWithEventoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class IngressosService {

    private final IngressosRepository repository;
    private final EventoRepository eventoRepository;


    @Transactional
    public IngressosWithEventoResponse getById(UUID id) {
        return findId(id);
    }

    @Transactional
    public List<IngressosWithEventoResponse> getAlls() {
        return IngressosWithEventoResponse.fromList(repository.findAll());
    }

    @Transactional
    public IngressosWithEventoResponse updateIngresso(UUID id, IngressosRequest req) {
        var ingressosModel = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingresso não encontrado"));
        ingressosModel.setValor(req.valor());
        ingressosModel.setModalidade(req.modalidade());
        ingressosModel.setTipoIngresso(TipoIngressos.valueOf(req.tipoIngressos()));
        ingressosModel.setEvento(eventoRepository.findById(req.eventoId())
                .orElseThrow(() -> new RuntimeException("Evento não encontrado")));
        var updatedIngresso = repository.save(ingressosModel);
        return IngressosWithEventoResponse.fromModel(updatedIngresso);
    }


    @Transactional
    public IngressosWithEventoResponse create(IngressosRequest req){
        var ingressosModel = new IngressosModel();
        ingressosModel.setValor(req.valor());
        ingressosModel.setModalidade(req.modalidade());
        ingressosModel.setTipoIngresso(TipoIngressos.valueOf(req.tipoIngressos()));
        ingressosModel.setEvento(eventoRepository.findById(req.eventoId())
                .orElseThrow(() -> new RuntimeException("Evento não encontrado")));
        var savedIngresso = repository.save(ingressosModel);
        return IngressosWithEventoResponse.fromModel(savedIngresso);
    }

    @Transactional
    public void delteIngressosByEventoId(UUID id) {
        repository.deleteById(id);
    }

    @Transactional
    private IngressosWithEventoResponse findId(UUID id) {
        var ingressosModel = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingresso não encontrado"));
        return IngressosWithEventoResponse.fromModel(ingressosModel);
    }
}
