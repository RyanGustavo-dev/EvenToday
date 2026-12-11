package com.dev.evenToday.model;

import com.dev.evenToday.model.enums.StatusEvento;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "eventos")
@Getter
@Setter
public class EventoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String descricao;

    private Integer capacidade;

    @Enumerated(EnumType.STRING)
    private StatusEvento statusEvento;

    @OneToMany(mappedBy = "evento")
    private List<IngressosModel> ingressos;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name="local_id")
    private LocalModel local;
}
