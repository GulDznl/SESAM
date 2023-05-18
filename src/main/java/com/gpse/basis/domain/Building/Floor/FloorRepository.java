package com.gpse.basis.domain.Building.Floor;

import com.gpse.basis.domain.Building.Building;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface FloorRepository extends CrudRepository<Floor, Long> {
    @Query("SELECT f FROM Floor f WHERE f.number = ?1")
    public Optional<Floor> findByNumber (Long number);
}