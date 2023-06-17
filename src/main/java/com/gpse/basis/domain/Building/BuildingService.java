package com.gpse.basis.domain.Building;

import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.Room.Room;
import com.gpse.basis.domain.RoomGroup.RoomGroup;

import java.util.List;
import java.util.Optional;

public interface BuildingService {
    //Gibt eine Liste aller Etagen in der Datenbank zurück
    List<Floor> getFloors();

    //Gibt die Etage mit der angegebenen id zurück
    Optional<Building> getBuildingById(Long id);

    Optional<Building> getBuildingByName(String name);

    //Fügt eine neue Etage in der Datenbank hinzu
    Building createNewBuilding(String name, String address, String owner);

    List<Building> getBuildingList();

    Optional<List<Room>> getRoomsInBuilding(Long id);

    Optional<List<RoomGroup>> getGroupsInBuilding(Long id);

    void addGroupToBuilding(Long id, RoomGroup group);


}
