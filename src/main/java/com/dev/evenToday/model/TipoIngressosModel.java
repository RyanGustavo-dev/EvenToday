package com.dev.evenToday.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "tipo_ingressos")
@Getter
@Setter
public class TipoIngressosModel {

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
