package com.gpse.basis.domain.Room;

import com.gpse.basis.domain.Users.Users;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface RoomRepository extends CrudRepository<Room, Long> {
    @Query("SELECT n from Room n WHERE n.roomName = ?1")
    public Optional<Room> findByRoomName(String roomName);
}