package com.dev.evenToday.catalog.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "venues")
@Getter
@Setter
public class Venue {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String name;

    private String street;

    private String neighborhood;

    private String city;

    private String state;

    private String number;

    private String zipCode;

    @OneToMany(mappedBy = "venue")
    private List<Event> events;

}
