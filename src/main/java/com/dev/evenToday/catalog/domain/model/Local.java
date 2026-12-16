package com.dev.evenToday.catalog.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "local")
@Getter
@Setter
public class Local {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String nome;

    private String logradouro;

    private String bairro;

    private String cidade;

    private String estado;

    private String numero;

    private String cep;

    @OneToMany(mappedBy = "local")
    private List<Eventos> eventoList;

}
