package com.dev.evenToday.repository;

import com.dev.evenToday.model.IngressosModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IngressosRepository extends JpaRepository<IngressosModel, UUID> {
}
