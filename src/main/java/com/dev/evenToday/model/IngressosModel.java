package com.dev.evenToday.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "ingressos")
@Getter
@Setter
public class IngressosModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private Double valor;
    private String modalidade;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "evento_id")
    private EventoModel evento;

    private String tipoIngresso;
}
