package com.dev.evenToday.catalog.application.service;


import com.dev.evenToday.catalog.api.dto.VenueUpdate;
import com.dev.evenToday.catalog.application.service.mapper.VenueMapper;
import com.dev.evenToday.catalog.domain.model.Venue;
import com.dev.evenToday.catalog.domain.repository.VenueRepository;
import com.dev.evenToday.catalog.api.dto.VenueRequest;
import com.dev.evenToday.catalog.api.dto.VenueResponse;
import com.dev.evenToday.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VenueService {

    private final VenueRepository repository;
    private final VenueMapper mapper;

    @Transactional
    public VenueResponse create(VenueRequest req){
        var venue = new Venue();
        venue.setName(req.name());
        venue.setStreet(req.street());
        venue.setNeighborhood(req.neighborhood());
        venue.setCity(req.city());
        venue.setState(req.state());
        venue.setNumber(req.number());
        venue.setZipCode(req.zipCode());
        return VenueResponse.from(repository.save(venue));
    }

    @Transactional
    public VenueResponse getById(UUID id){
        return findById(id);
    }

    @Transactional
    public List<VenueResponse> getAlls(){
        return VenueResponse.fromList(repository.findAll());
    }

    @Transactional
    public VenueResponse update(UUID id, VenueUpdate req){
        var venue = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found"));

        mapper.updateEntity(req, venue);
        return VenueResponse.from(venue);

    }

    @Transactional
    public ResponseEntity<String> deleteById(UUID id){
        var venue = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found"));
        repository.delete(venue);
        return ResponseEntity.ok("Venue deleted successfully");
    }

    @Transactional
    private VenueResponse findById(UUID id){
        return VenueResponse.from(repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found")));
    }
}
