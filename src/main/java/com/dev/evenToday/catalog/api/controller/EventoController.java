package com.dev.evenToday.catalog.api.controller;

import com.dev.evenToday.catalog.application.service.EventoService;
import com.dev.evenToday.catalog.api.dto.EventoRequest;
import com.dev.evenToday.catalog.api.dto.EventoResponse;
import com.dev.evenToday.catalog.api.dto.EventoUpdate;
import com.dev.evenToday.catalog.api.dto.EventoWithIngressosResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/eventos")
@RequiredArgsConstructor
public class EventoController {

    private final EventoService eventoService;

    @GetMapping("/{id}")
    public EventoWithIngressosResponse getEventoById(@PathVariable UUID id) {
        return eventoService.getById(id);
    }

    @GetMapping
    public List<EventoWithIngressosResponse> getEventos() {
        return eventoService.getAlls();
    }

    @PutMapping("/{id}")
    public EventoResponse updateEvento(@PathVariable UUID id, @Valid @RequestBody EventoUpdate request)
    {
        return eventoService.updateEvento(id, request);
    }

    @PostMapping
    public ResponseEntity<EventoResponse> createEvento(@Valid @RequestBody EventoRequest request)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(eventoService.createEvento(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEvento(@PathVariable UUID id) {
       return eventoService.deleteEventoById(id);
    }


    @PostMapping("/{id}/publicar")
    public EventoResponse publicarEvento(@PathVariable UUID id) {
        return eventoService.publicEvent(id);
    }

    @PostMapping("/{id}/cancelar")
    public EventoResponse cancelarEvento(@PathVariable UUID id) {
        return eventoService.cancelEvent(id);
    }

    @PostMapping("/{id}/finalizar")
    public EventoResponse finalizarEvento(@PathVariable UUID id) {
        return eventoService.endEvent(id);
    }

}
