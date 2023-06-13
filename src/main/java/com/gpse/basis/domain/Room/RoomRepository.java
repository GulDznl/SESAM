package com.gpse.basis.domain.Room;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

/**
 * Repository für die Räume.
 */
public interface RoomRepository extends CrudRepository<Room, Long> {
    @Query("SELECT n from Room n WHERE n.roomName = ?1")
    public Optional<Room> findByRoomName(String roomName);
}
