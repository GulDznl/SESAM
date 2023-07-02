package com.gpse.basis.domain.Room;

import com.gpse.basis.domain.Users.Users;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface RoomRepository extends CrudRepository<Room, Long> {
    @Query("SELECT n from Room n WHERE n.roomName = ?1")
    public Optional<Room> findByRoomName(String roomName);

    @Query("SELECT r FROM Room r " +
            "JOIN r.doorList d " +
            "JOIN d.credentialList c " +
            "WHERE r.floor.id = :floorId " +
            "AND c.name = :credentialName")
    List<Room> findByFloorIdAndCredentialName(@Param("floorId") Long floorId, @Param("credentialName") String credentialName);
}