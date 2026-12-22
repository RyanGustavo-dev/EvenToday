package com.dev.evenToday.catalog.api.controller;

import com.dev.evenToday.catalog.api.dto.VenueUpdate;
import com.dev.evenToday.catalog.application.service.VenueService;
import com.dev.evenToday.catalog.api.dto.VenueRequest;
import com.dev.evenToday.catalog.api.dto.VenueResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/venues")
@RequiredArgsConstructor
public class VenueController {

    private final VenueService venueService;

    @GetMapping
    public List<VenueResponse> getAllVenues(){
        return venueService.getAlls();
    }

    @GetMapping("/{id}")
    public VenueResponse getVenueById(@PathVariable UUID id) {
        return venueService.getById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteVenue(@PathVariable UUID id) {
        return venueService.deleteById(id);
    }

    @PostMapping
    public ResponseEntity<VenueResponse> createVenue(@Valid @RequestBody VenueRequest venueRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(venueService.create(venueRequest));
    }

    @PutMapping("/{id}")
    public VenueResponse updateVenue(@Valid @RequestBody VenueUpdate req, @PathVariable UUID id){
        return venueService.update(id, req);
    }

}
