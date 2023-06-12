package com.gpse.basis.domain.Room;

import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.Door.Door;
import com.gpse.basis.web.RoomExistException;

import java.util.List;
import java.util.Optional;

public interface RoomService {

    //Gibt eine Liste aller Räume in der Datenbank zurück
    List<Room> getRooms();

    //Gibt den Raum mit der angegebenen id zurück
    Optional<Room> getRoomByRoomName(String roomName);

    //Fügt einen neuen Raum in der Datenbank hinzu
    Room createNewRoom(String roomName, Floor floor) throws RoomExistException;

    void updateRoom(Optional<Room> room);

    void deleteRoom(Room room);
}
