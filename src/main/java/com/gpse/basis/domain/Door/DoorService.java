package com.gpse.basis.domain.Door;

import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Room.Room;
import com.gpse.basis.web.DoorExistException;
import com.gpse.basis.web.RoomExistException;

import java.util.List;
import java.util.Optional;

public interface DoorService {
    //Fügt einen neuen Raum in der Datenbank hinzu
    Door createNewDoor(String doorName, List<Credential> credentialList) throws DoorExistException;

    void updateDoor(Optional<Door> door);

    List<Door> getDoorList();

    void deleteDoor(Door door);

    Door getDoor(String doorName);

}
