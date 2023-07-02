package com.gpse.basis.domain.Room;

import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.Credentials.Credential;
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

    /**
     * This method return all rooms, that have doors configured with a credential
     * holding the given credential name.
     *
     * @param floorId The floor to search the rooms for.
     * @param credentialName The name of the credential to search.
     * @return the rooms, that have doors configured with a credential
     * holding the given credential name.
     */
    List<Room> searchCredentialsForFloor(Long floorId, String credentialName);
}
