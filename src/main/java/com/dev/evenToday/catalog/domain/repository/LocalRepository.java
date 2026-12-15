package com.dev.evenToday.catalog.domain.repository;

import com.dev.evenToday.catalog.domain.model.Local;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LocalRepository extends JpaRepository<Local, UUID> {
}
