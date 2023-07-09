package com.gpse.basis.domain.Building;

import com.gpse.basis.domain.Building.floor.Floor;
import com.gpse.basis.domain.room.Room;
import com.gpse.basis.domain.room_group.RoomGroup;

import java.util.List;
import java.util.Optional;

/**
 * Service für die Building Klasse.
 */
public interface BuildingService {

    /**
     * Gibt eine Liste aller Etagen in der Datenbank zurück.
     * @return Etagenliste
     */
    List<Floor> getFloors();

    /**
     * Gibt das Gebäude mit der angegebenen id zurück.
     * @param id
     * @return Das gesuchte Gebäude
     */
    Optional<Building> getBuildingById(Long id);

    /**
     * Gibt das gebäude mit dem angegebenen Namen zurück.
     * @param name
     * @return Das gesuchte Gebäude
     * @throws BuildingNameNotFoundException
     */
    public Optional<Building> getBuildingByName(String name) throws BuildingNameNotFoundException;

    //Fügt eine neue Etage in der Datenbank hinzu
    Building createNewBuilding(String name, String address, String owner);

    /**
     * Gibt eine Liste aller Gebäude in der Datenbank zurück.
     * @return Gebäudeliste
     */
    List<Building> getBuildingList();

    Optional<List<Room>> getRoomsInBuilding(Long id);

    Optional<List<RoomGroup>> getGroupsInBuilding(Long id);

    void addGroupToBuilding(Long id, RoomGroup group);


}
