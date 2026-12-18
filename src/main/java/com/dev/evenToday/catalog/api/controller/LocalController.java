package com.dev.evenToday.catalog.api.controller;

import com.dev.evenToday.catalog.api.dto.LocalUpdate;
import com.dev.evenToday.catalog.application.service.LocalService;
import com.dev.evenToday.catalog.api.dto.LocalRequest;
import com.dev.evenToday.catalog.api.dto.LocalResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/locals")
@RequiredArgsConstructor
public class LocalController {

    private final LocalService localService;

    @GetMapping
    public List<LocalResponse> getAllLocals(){
        return localService.getAlls();
    }

    @GetMapping("/{id}")
    public LocalResponse getLocalById(@PathVariable UUID id) {
        return localService.getById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteLocal(@PathVariable UUID id) {
        return localService.deleteById(id);
    }

    @PostMapping
    public ResponseEntity<LocalResponse> createLocal(@Valid @RequestBody LocalRequest localRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(localService.create(localRequest));
    }

    @PutMapping("/{id}")
    public LocalResponse updateLocal(@Valid @RequestBody LocalUpdate req, @PathVariable UUID id){
        return localService.update(id, req);
    }

}
