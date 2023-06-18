package com.gpse.basis.domain.Building;

import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.Users.UsersNotFoundException;

import java.util.List;
import java.util.Optional;

public interface BuildingService {
    //Gibt eine Liste aller Etagen in der Datenbank zurück
    List<Floor> getFloors();

    //Gibt die Etage mit der angegebenen id zurück
    Optional<Building> getBuildingById(Long id);

    public Optional<Building> getBuildingByName(String name) throws BuildingNameNotFoundException;

    //Fügt eine neue Etage in der Datenbank hinzu
    Building createNewBuilding(String name, String address, String owner);

    List<Building> getBuildingList();
}
