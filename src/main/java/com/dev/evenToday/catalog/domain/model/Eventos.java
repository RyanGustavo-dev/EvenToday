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
@Table(name = "eventos")
@Data
public class Eventos {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String nome;

    private String descricao;

    private Integer capacidade;

    private Instant data_evento;

    @Enumerated(EnumType.STRING)
    @Setter(AccessLevel.NONE)
    private StatusEvent statusEvent = StatusEvent.RASCUNHO;

    @OneToMany(mappedBy = "evento")
    private List<TicketType> ingressos;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name="local_id")
    private Local local;

    public void setStatusEvent(StatusEvent statusEvent) {
        if(!this.statusEvent.isTransition(statusEvent)) {
            throw new TransictionStatusInvalidException("Transição de status inválida: "
                    + this.statusEvent + " para " + statusEvent);
        }
        this.statusEvent = statusEvent;
    }
}
