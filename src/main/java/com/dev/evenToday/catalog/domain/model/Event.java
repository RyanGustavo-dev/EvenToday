package com.dev.evenToday.catalog.domain.model;

import com.dev.evenToday.catalog.domain.enums.StatusEvent;
import com.dev.evenToday.shared.exception.TransictionStatusInvalidException;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Setter;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "events")
@Data
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String name;

    private String description;

    private Integer capacity;

    private Instant eventDate;

    @Enumerated(EnumType.STRING)
    @Setter(AccessLevel.NONE)
    private StatusEvent statusEvent = StatusEvent.DRAFT;

    @OneToMany(mappedBy = "event")
    private List<TicketType> ticketTypes;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "venue_id")
    private Venue venue;

    public void setStatusEvent(StatusEvent statusEvent) {
        if(!this.statusEvent.isTransition(statusEvent)) {
            throw new TransictionStatusInvalidException("Transição de status inválida: "
                    + this.statusEvent + " para " + statusEvent);
        }
        this.statusEvent = statusEvent;
    }
}
