package com.gpse.basis.domain.Door;

import com.gpse.basis.domain.Room.Room;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface DoorRepository extends CrudRepository<Door, Long> {
    @Query("SELECT n from Door n WHERE n.doorName = ?1")
    public Optional<Door> findByDoorName(String doorName);
}
