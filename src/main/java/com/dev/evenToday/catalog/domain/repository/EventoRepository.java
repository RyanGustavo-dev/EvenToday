package com.dev.evenToday.catalog.domain.repository;

import com.dev.evenToday.catalog.domain.model.Eventos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EventoRepository extends JpaRepository<Eventos, UUID> {
}
