package com.dev.evenToday.controller;

import com.dev.evenToday.service.LocalService;
import com.dev.evenToday.service.dto.LocalRequest;
import com.dev.evenToday.service.dto.LocalResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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
    public void deleteLocal(@PathVariable UUID id) {
        localService.delete(id);
    }

    @PostMapping
    public LocalResponse createLocal(@Valid @RequestBody LocalRequest localRequest){
        return localService.create(localRequest);
    }

    @PutMapping("/{id}")
    public LocalResponse updateLocal(@Valid @RequestBody LocalRequest localRequest, @PathVariable UUID id){
        return localService.update(id, localRequest);
    }

}
