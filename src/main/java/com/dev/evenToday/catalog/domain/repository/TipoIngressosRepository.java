package com.dev.evenToday.catalog.domain.repository;

import com.dev.evenToday.catalog.domain.model.TipoIngressos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TipoIngressosRepository extends JpaRepository<TipoIngressos, UUID> {
}
