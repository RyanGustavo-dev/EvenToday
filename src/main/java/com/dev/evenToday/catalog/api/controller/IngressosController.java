package com.dev.evenToday.catalog.api.controller;


import com.dev.evenToday.catalog.api.dto.TipoIngressoUpdate;
import com.dev.evenToday.catalog.application.service.TipoIngressosService;
import com.dev.evenToday.catalog.api.dto.TipoIngressosRequest;
import com.dev.evenToday.catalog.api.dto.TipoIngressosWithEventoResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/ingressos")
@RequiredArgsConstructor
public class IngressosController {

    private final TipoIngressosService service;

    @GetMapping
    public List<TipoIngressosWithEventoResponse> getAllIngressos() {
        return service.getAlls();
    }

    @GetMapping("/{id}")
    public TipoIngressosWithEventoResponse getIngressoById(@PathVariable UUID id){
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteIngresso(@PathVariable UUID id){
        return service.deleteIngressosById(id);
    }

    @PutMapping("/{id}")
    public TipoIngressosWithEventoResponse updateIngresso(@PathVariable UUID id, @Valid @RequestBody TipoIngressoUpdate req) {
        return service.updateIngresso(id, req);
    }

    @PostMapping
    public ResponseEntity<TipoIngressosWithEventoResponse> createIngresso(@Valid @RequestBody TipoIngressosRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }


}
