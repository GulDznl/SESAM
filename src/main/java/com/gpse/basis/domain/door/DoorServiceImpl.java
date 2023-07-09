package com.gpse.basis.domain.door;

import com.gpse.basis.domain.credentials.Credential;
import com.gpse.basis.web.DoorExistException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementiert die Methoden von DoorService.
 */
@Service
public class DoorServiceImpl implements DoorService {

    private final DoorRepository doorRepository;

    @Autowired
    public DoorServiceImpl(final DoorRepository doorRepository) {
        this.doorRepository = doorRepository;
    }

    /**
     * Erstellt eine neue Tür
     * @param doorName name der Tür
     * @param credentialList Credentiallist die die Tür benötigt
     * @return gibt eine Tür als KLasse zurück
     * @throws DoorExistException
     */
    @Override
    public Door createNewDoor(String doorName, List<Credential> credentialList) throws DoorExistException {
        final Door door = new Door(doorName.toUpperCase(),  credentialList);
        if (doorRepository.findByDoorName(doorName).isPresent()) {
            throw new DoorExistException();
        }
        return doorRepository.save(door);
    }

    @Override
    public void updateDoor(Optional<Door> door) {
        doorRepository.save(door.get());
    }

    @Override
    public List<Door> getDoorList() {
        final List<Door> doorList = new ArrayList<>();

        doorRepository.findAll().forEach(doorList::add);

        return doorList;
    }

    @Override
    public void deleteDoor(Door door) {
        doorRepository.delete(door);
    }

    @Override
    public Door getDoor(String doorName) {
        return doorRepository.findByDoorName(doorName).get();
    }

}
