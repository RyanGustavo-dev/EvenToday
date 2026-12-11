package com.dev.evenToday.controller;


import com.dev.evenToday.service.IngressosService;
import com.dev.evenToday.service.dto.IngressosRequest;
import com.dev.evenToday.service.dto.IngressosWithEventoResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/ingressos")
@RequiredArgsConstructor
public class IngressosController {

    private final IngressosService service;

    @GetMapping
    public List<IngressosWithEventoResponse> getAllIngressos() {
        return service.getAlls();
    }

    @GetMapping("/{id}")
    public IngressosWithEventoResponse getIngressoById(@PathVariable UUID id){
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteIngresso(@PathVariable UUID id){
        service.delteIngressosByEventoId(id);
    }

    @PutMapping("/{id}")
    public IngressosWithEventoResponse updateIngresso(@PathVariable UUID id, @Valid @RequestBody IngressosRequest req) {
        return service.updateIngresso(id, req);
    }

    @PostMapping
    public IngressosWithEventoResponse createIngresso(@Valid @RequestBody IngressosRequest req) {
        return service.create(req);
    }


}
