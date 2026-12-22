package com.dev.evenToday.catalog.application.service;

import com.dev.evenToday.catalog.api.dto.TicketTypeUpdate;
import com.dev.evenToday.catalog.application.service.mapper.TicketTypeMapper;
import com.dev.evenToday.catalog.domain.model.TicketType;
import com.dev.evenToday.catalog.domain.repository.EventRepository;
import com.dev.evenToday.catalog.domain.repository.TicketTypeRepository;
import com.dev.evenToday.catalog.api.dto.TicketTypeRequest;
import com.dev.evenToday.catalog.api.dto.TicketTypeWithEventResponse;
import com.dev.evenToday.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TicketTypeService {

    private final TicketTypeRepository repository;
    private final EventRepository eventRepository;
    private final TicketTypeMapper mapper;


    @Transactional
    public TicketTypeWithEventResponse getById(UUID id) {
        return findId(id);
    }

    @Transactional
    public List<TicketTypeWithEventResponse> getAlls() {
        return TicketTypeWithEventResponse.fromList(repository.findAll());
    }

    @Transactional
    public TicketTypeWithEventResponse updateTicketType(UUID id, TicketTypeUpdate req) {
        var ticketType = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket type not found"));

        var event = eventRepository.findById(req.eventId())
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));


        mapper.updateEntity(req, ticketType);
        ticketType.setEvent(event);
        return TicketTypeWithEventResponse.fromModel(ticketType);
    }


    @Transactional
    public TicketTypeWithEventResponse create(TicketTypeRequest req){
        var ticketType = new TicketType();
        ticketType.setPrice(req.price());
        ticketType.setModality(req.modality());
        ticketType.setCategory(req.category());
        ticketType.setEvent(eventRepository.findById(req.eventId())
                .orElseThrow(() -> new ResourceNotFoundException("Ticket type not found")));
        var savedTicketType = repository.save(ticketType);
        return TicketTypeWithEventResponse.fromModel(savedTicketType);
    }

    @Transactional
    public ResponseEntity<String> deleteTicketTypeById(UUID id) {
        var ticketType = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket type not found"));
        repository.delete(ticketType);
        return ResponseEntity.ok("TicketType deleted sucessfully");
    }

    @Transactional
    private TicketTypeWithEventResponse findId(UUID id) {
        var ticketType = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket type not found"));
        return TicketTypeWithEventResponse.fromModel(ticketType);
    }
}
