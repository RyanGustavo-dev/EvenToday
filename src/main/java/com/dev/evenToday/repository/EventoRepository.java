package com.dev.evenToday.repository;

import com.dev.evenToday.model.EventoModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EventoRepository extends JpaRepository<EventoModel, UUID> {
}
