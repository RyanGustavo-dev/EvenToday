package com.dev.evenToday.catalog.api.controller;

import com.dev.evenToday.catalog.application.service.EventoService;
import com.dev.evenToday.catalog.api.dto.EventoRequest;
import com.dev.evenToday.catalog.api.dto.EventoResponse;
import com.dev.evenToday.catalog.api.dto.EventoUpdate;
import com.dev.evenToday.catalog.api.dto.EventoWithIngressosResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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

    @PatchMapping("/{id}")
    public EventoResponse updateEvento(@PathVariable UUID id, @Valid @RequestBody EventoUpdate request)
    {
        return eventoService.updateEvento(id, request);
    }

    @PostMapping
    public EventoResponse createEvento(@Valid @RequestBody EventoRequest request)
    {
        return eventoService.createEvento(request);
    }

    @DeleteMapping("/{id}")
    public void deleteEvento(@PathVariable UUID id) {
        eventoService.deleteEventoById(id);
    }


}
