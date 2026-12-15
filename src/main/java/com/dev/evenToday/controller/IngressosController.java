package com.dev.evenToday.controller;


import com.dev.evenToday.service.TipoIngressosService;
import com.dev.evenToday.service.dto.TipoIngressosRequest;
import com.dev.evenToday.service.dto.TipoIngressosWithEventoResponse;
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
    public TipoIngressosWithEventoResponse updateIngresso(@PathVariable UUID id, @Valid @RequestBody TipoIngressosRequest req) {
        return service.updateIngresso(id, req);
    }

    @PostMapping
    public TipoIngressosWithEventoResponse createIngresso(@Valid @RequestBody TipoIngressosRequest req) {
        return service.create(req);
    }


}
