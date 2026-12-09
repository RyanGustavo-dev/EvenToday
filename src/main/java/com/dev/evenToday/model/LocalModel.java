package com.dev.evenToday.model;

import com.dev.evenToday.model.enums.StatusEvento;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "local")
@Getter
@Setter
public class LocalModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String logradouro;

    private String bairro;

    private String cidade;

    private String estado;

    @Enumerated(EnumType.STRING)
    private StatusEvento statusEvento;

    @OneToMany(mappedBy = "local")
    private List<EventoModel> eventoList;

}
