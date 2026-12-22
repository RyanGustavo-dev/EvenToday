package com.dev.evenToday.catalog.domain.model;

import com.dev.evenToday.catalog.domain.enums.StatusEvento;
import com.dev.evenToday.shared.exception.TransictionStatusInvalidException;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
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
    private StatusEvento statusEvento = StatusEvento.RASCUNHO;

    @OneToMany(mappedBy = "evento")
    private List<TipoIngressos> ingressos;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name="local_id")
    private Local local;

    public void setStatusEvento(StatusEvento statusEvento) {
        if(!this.statusEvento.isTransition(statusEvento)) {
            throw new TransictionStatusInvalidException("Transição de status inválida: "
                    + this.statusEvento + " para " + statusEvento);
        }
        this.statusEvento = statusEvento;
    }
}
