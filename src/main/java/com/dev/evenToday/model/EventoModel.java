package com.dev.evenToday.model;

import com.dev.evenToday.model.enums.StatusEvento;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "eventos")
@Getter
@Setter
public class EventoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String nome;

    private String descricao;

    private Integer capacidade;

    private Instant data_evento;

    @Enumerated(EnumType.STRING)
    private StatusEvento statusEvento;

    @OneToMany(mappedBy = "evento")
    private List<TipoIngressosModel> ingressos;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name="local_id")
    private LocalModel local;
}
