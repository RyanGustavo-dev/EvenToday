package com.dev.evenToday.model;

import com.dev.evenToday.model.enums.StatusEvento;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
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
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String nome;

    private String logradouro;

    private String bairro;

    private String cidade;

    private String estado;

    @OneToMany(mappedBy = "local")
    private List<EventoModel> eventoList;

}
