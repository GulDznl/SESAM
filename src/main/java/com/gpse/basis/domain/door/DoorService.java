package com.gpse.basis.domain.door;

import com.gpse.basis.domain.credentials.Credential;
import com.gpse.basis.web.DoorExistException;
import java.util.List;
import java.util.Optional;

/**
 * Service für die Türen.
 */
public interface DoorService {

    /**
     * Fügt einen neuen Raum in der Datenbank hinzu.
     * @param doorName
     * @param credentialList
     * @return Erstellter Raum
     * @throws DoorExistException
     */
    Door createNewDoor(String doorName, List<Credential> credentialList) throws DoorExistException;

    /**
     * Aktualisiert die angegebene Tür.
     * @param door
     */
    void updateDoor(Optional<Door> door);

    /**
     * Gibt eine Liste aller Türen in der Datenbank zurück.
     * @return Liste aller Türen
     */
    List<Door> getDoorList();

    void deleteDoor(Door door);

    /**
     * Gibt die Tür mit dem angegebenen Namen zurück.
     * @param doorName
     * @return Gesuchte Tür
     */
    Door getDoor(String doorName);

}
