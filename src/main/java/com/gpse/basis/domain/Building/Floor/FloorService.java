package com.gpse.basis.domain.Building.Floor;

import com.gpse.basis.domain.Building.Building;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface FloorService {

    //Gibt eine Liste aller Etagen in der Datenbank zurück
    List<Floor> getFloors();

    //Gibt die Etage mit der angegebenen id zurück
    Optional<Floor> getFloorById(Long id);

    Optional<Floor> getFloorByNumber(Long number);

    //Fügt eine neue Etage in der Datenbank hinzu
    Floor createNewFloor(Long number, Building building);
}