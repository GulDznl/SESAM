package com.gpse.basis.domain.Building.floor;

import com.gpse.basis.domain.Building.Building;
import java.util.List;
import java.util.Optional;

/**
 * Service für die Floor Klasse.
 */
public interface FloorService {

    /**
     * Gibt eine Liste aller Etagen in der Datenbank zurück.
     * @return Etagenliste
     */

    List<Floor> getFloors();
    /**
     * Gibt die Etage mit der angegebenen id zurück.
     * @param id
     * @return Die gesuchte Etage
     */
    Optional<Floor> getFloorById(Long id);

    /**
     * Fügt eine neue Etage in der Datenbank hinzu.
     * @param number
     * @param building
     * @return Die erstellte Etage
     */
    Floor createNewFloor(Long number, Building building);
}
