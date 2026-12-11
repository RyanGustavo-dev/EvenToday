package com.dev.evenToday.repository;

import com.dev.evenToday.model.IngressosModel;
import com.dev.evenToday.model.LocalModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LocalRepository extends JpaRepository<LocalModel, UUID> {
}
