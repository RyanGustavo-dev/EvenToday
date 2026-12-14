package com.dev.evenToday.model;

import com.dev.evenToday.model.enums.StatusEvento;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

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

    private String descricao;

    private Integer capacidade;

    private Instant data_evento;

    @Enumerated(EnumType.STRING)
    private StatusEvento statusEvento;

    @OneToMany(mappedBy = "evento")
    private List<IngressosModel> ingressos;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name="local_id")
    private LocalModel local;
}
