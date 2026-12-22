package com.dev.evenToday.catalog.domain.repository;

import com.dev.evenToday.catalog.domain.model.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface VenueRepository extends JpaRepository<Venue, UUID> {
}
