package com.dev.evenToday.repository;

import com.dev.evenToday.model.TipoIngressosModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TipoIngressosRepository extends JpaRepository<TipoIngressosModel, UUID> {
}
