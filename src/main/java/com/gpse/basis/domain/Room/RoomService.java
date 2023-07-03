package com.gpse.basis.domain.Room;

import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.web.RoomExistException;

import java.util.List;
import java.util.Optional;

/**
 * Service für die Räume.
 */
public interface RoomService {

    /**
     * Gibt eine Liste aller Räume in der Datenbank zurück.
     * @return Liste aller Räume
     */
    List<Room> getRooms();

    /**
     * Gibt den Raum mit der angegebenen id zurück.
     * @param roomName
     * @return Der gesuchte Raum
     */
    Optional<Room> getRoomByRoomName(String roomName);

    /**
     * Fügt einen neuen Raum in der Datenbank hinzu.
     * @param roomName
     * @param floor
     * @return Der erstellte Raum
     * @throws RoomExistException
     */
    Room createNewRoom(String roomName, Floor floor) throws RoomExistException;

    /**
     * Aktualisiert den angegebenen Raum.
     * @param room
     */
    void updateRoom(Optional<Room> room);

    /**
     * LÖscht einen Raum
     * @param room
     */
    void deleteRoom(Room room);
}

