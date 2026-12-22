package com.dev.evenToday.catalog.domain.repository;

import com.dev.evenToday.catalog.domain.model.TicketType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TicketTypeRepository extends JpaRepository<TicketType, UUID> {
}
