package com.dev.evenToday.model;

import com.dev.evenToday.model.enums.TipoIngressos;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "ingressos")
@Getter
@Setter
public class IngressosModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private Double valor;
    private String modalidade;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "evento_id")
    private EventoModel evento;

    @Enumerated(EnumType.STRING)
    private TipoIngressos tipoIngresso;
}
