package com.dev.evenToday.catalog.application.service;

import com.dev.evenToday.catalog.api.dto.*;
import com.dev.evenToday.catalog.application.service.mapper.EventMapper;
import com.dev.evenToday.catalog.domain.model.Event;
import com.dev.evenToday.catalog.domain.enums.StatusEvent;
import com.dev.evenToday.catalog.domain.repository.EventRepository;
import com.dev.evenToday.catalog.domain.repository.VenueRepository;


import com.dev.evenToday.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository repository;
    private final VenueRepository venueRepository;
    private final EventMapper eventMapper;

    @Transactional
    public EventWithTicketTypesResponse getById(UUID id) {
        return getEventById(id);
    }

    @Transactional
    public List<EventWithTicketTypesResponse> getEvents() {
        return EventWithTicketTypesResponse.fromModel(repository.findAll());
    }

    @Transactional
    public EventResponse updateEvent(UUID id, EventUpdate request) {
        var event = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        var venue = venueRepository.findById(request.venueId())
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found"));


        eventMapper.updateEntity(request, event);
        event.setVenue(venue);
        return EventResponse.fromModel(event);
    }

    @Transactional
    public EventResponse createEvent(EventRequest request) {
        var event = new Event();
        event.setName(request.name());
        event.setEventDate(request.eventDate());
        event.setDescription(request.description());
        event.setCapacity(request.capacity());
        event.setVenue(venueRepository.findById(request.venueId())
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found")));
        var savedEvent = repository.save(event);
        return EventResponse.fromModel(savedEvent);
    }

    @Transactional
    public ResponseEntity<String> deleteEventById(UUID id) {
        var event = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        repository.delete(event);
        return ResponseEntity.ok("Event deleted successfully");
    }

    @Transactional
    private EventWithTicketTypesResponse getEventById(UUID id) {
        var event = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        return EventWithTicketTypesResponse.fromModel(
                event.getId(),
                event.getName(),
                event.getEventDate(),
                event.getDescription(),
                event.getCapacity(),
                VenueResponse.from(event.getVenue()),
                event.getStatusEvent(),
                event.getTicketTypes().stream()
                        .map(TicketTypeResponse::fromModel)
                        .toList()
        );
    }

    @Transactional
    public EventResponse publishEvent(UUID id){
        return alterStatus(id, StatusEvent.AVAILABLE);
    }

    @Transactional
    public EventResponse cancelEvent(UUID id){
        return alterStatus(id, StatusEvent.CANCELED);
    }

    @Transactional
    public EventResponse endEvent(UUID id){
        return alterStatus(id, StatusEvent.FINISHED);
    }


    @Transactional
    public EventResponse alterStatus(UUID id, StatusEvent statusEvent){
        var event = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        event.setStatusEvent(statusEvent);
        return EventResponse.fromModel(event);
    }
}
