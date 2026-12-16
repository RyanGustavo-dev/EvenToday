package com.dev.evenToday.catalog.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "tipo_ingressos")
@Getter
@Setter
public class TipoIngressos {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private BigDecimal valor;
    private String modalidade;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "evento_id")
    private Eventos evento;

    private String tipoIngresso;
}
