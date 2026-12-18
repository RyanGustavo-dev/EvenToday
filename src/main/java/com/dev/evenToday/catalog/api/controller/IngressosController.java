package com.dev.evenToday.catalog.api.controller;


import com.dev.evenToday.catalog.api.dto.TipoIngressoUpdate;
import com.dev.evenToday.catalog.application.service.TipoIngressosService;
import com.dev.evenToday.catalog.api.dto.TipoIngressosRequest;
import com.dev.evenToday.catalog.api.dto.TipoIngressosWithEventoResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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
    public void deleteIngresso(@PathVariable UUID id){
        service.delteIngressosByEventoId(id);
    }

    @PutMapping("/{id}")
    public TipoIngressosWithEventoResponse updateIngresso(@PathVariable UUID id, @Valid @RequestBody TipoIngressoUpdate req) {
        return service.updateIngresso(id, req);
    }

    @PostMapping
    public TipoIngressosWithEventoResponse createIngresso(@Valid @RequestBody TipoIngressosRequest req) {
        return service.create(req);
    }


}
