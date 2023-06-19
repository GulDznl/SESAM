package com.gpse.basis.domain.Canvas;

import com.gpse.basis.domain.Building.Building;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface CanvasRepository extends JpaRepository<Canvas, Long> {

    @Query("SELECT c FROM Canvas c WHERE c.floor.id = ?1")
    public Optional<Canvas> findByFloor(Long floorId);

}
