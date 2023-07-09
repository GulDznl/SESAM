package com.gpse.basis.domain.room_group;

import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.room.Room;

import java.util.List;
import java.util.Optional;

public interface RoomGroupService {

    //Gibt eine Liste aller Etagen in der Datenbank zurück
//    List<RoomGroup> getAllFloors(Long id);

    //Gibt die Etage mit der angegebenen id zurück
    Optional<RoomGroup> getGroupById(Long id);

    //Fügt eine neue Etage in der Datenbank hinzu
    RoomGroup createNewGroup(String name, Building building);

    RoomGroup changeRoomList(String id, List<Room> c);

    RoomGroup addRoomToList(Long id, Room room);
}