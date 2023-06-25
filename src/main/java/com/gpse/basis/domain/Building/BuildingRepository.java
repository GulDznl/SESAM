package com.gpse.basis.domain.Building;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

/**
 * Repository für die Gebäude.
 */
public interface BuildingRepository extends CrudRepository<Building, Long> {
    @Query("SELECT b FROM Building b WHERE b.name = ?1")
    public Optional<Building> findByName(String name);
}
