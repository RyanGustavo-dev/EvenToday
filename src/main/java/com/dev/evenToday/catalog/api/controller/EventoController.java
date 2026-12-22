package com.dev.evenToday.catalog.api.controller;

import com.dev.evenToday.catalog.api.dto.*;
import com.dev.evenToday.catalog.application.service.EventService;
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

    private final EventService eventService;

    @GetMapping("/{id}")
    public EventWithIngressosResponse getEventById(@PathVariable UUID id) {
        return eventService.getById(id);
    }

    @GetMapping
    public List<EventWithIngressosResponse> getEvents() {
        return eventService.getEvents();
    }

    @PutMapping("/{id}")
    public EventResponse updateEvent(@PathVariable UUID id, @Valid @RequestBody EventUpdate request)
    {
        return eventService.updateEvent(id, request);
    }

    @PostMapping
    public ResponseEntity<EventResponse> createEvent(@Valid @RequestBody EventRequest request)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(eventService.createEvent(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEvent(@PathVariable UUID id) {
       return eventService.deleteEventById(id);
    }


    @PostMapping("/{id}/publicar")
    public EventResponse publicEvent(@PathVariable UUID id) {
        return eventService.publicEvent(id);
    }

    @PostMapping("/{id}/cancelar")
    public EventResponse cancelEvent(@PathVariable UUID id) {
        return eventService.cancelEvent(id);
    }

    @PostMapping("/{id}/finalizar")
    public EventResponse endEvent(@PathVariable UUID id) {
        return eventService.endEvent(id);
    }

}
