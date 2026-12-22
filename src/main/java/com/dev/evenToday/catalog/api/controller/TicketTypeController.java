package com.dev.evenToday.catalog.api.controller;


import com.dev.evenToday.catalog.api.dto.TicketTypeUpdate;
import com.dev.evenToday.catalog.application.service.TicketTypeService;
import com.dev.evenToday.catalog.api.dto.TicketTypeRequest;
import com.dev.evenToday.catalog.api.dto.TicketTypeWithEventResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/ticket-types")
@RequiredArgsConstructor
public class TicketTypeController {

    private final TicketTypeService service;

    @GetMapping
    public List<TicketTypeWithEventResponse> getAllTicketTypes() {
        return service.getAlls();
    }

    @GetMapping("/{id}")
    public TicketTypeWithEventResponse getTicketTypeById(@PathVariable UUID id){
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTicketType(@PathVariable UUID id){
        return service.deleteTicketTypeById(id);
    }

    @PutMapping("/{id}")
    public TicketTypeWithEventResponse updateTicketType(@PathVariable UUID id, @Valid @RequestBody TicketTypeUpdate req) {
        return service.updateTicketType(id, req);
    }

    @PostMapping
    public ResponseEntity<TicketTypeWithEventResponse> createTicketType(@Valid @RequestBody TicketTypeRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }


}
