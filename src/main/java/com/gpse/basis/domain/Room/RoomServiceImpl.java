package com.gpse.basis.domain.Room;

import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.Door.Door;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.web.RoomExistException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementiert die Methoden von RoomService.
 */
@Service
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;

    @Autowired
    public RoomServiceImpl(final RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public List<Room> getRooms() {
        final List<Room> rooms = new ArrayList<>();

        roomRepository.findAll().forEach(rooms::add);

        return rooms;
    }

    /**
     * getRoomByRoomName
     * @param roomName
     * @return
     */
    @Override
    public Optional<Room> getRoomByRoomName(String roomName) {
        return roomRepository.findByRoomName(roomName);
    }


    @Override
    public Room createNewRoom(String roomName, Floor floor) throws RoomExistException {
        final Room room = new Room(roomName, floor);
        if (roomRepository.findByRoomName(roomName).isPresent()) {
            throw new RoomExistException();
        }
        return roomRepository.save(room);
    }

    @Override
    public void updateRoom(Optional<Room> room) {
        roomRepository.save(room.get());
    }

    @Override
    public void deleteRoom(Room room) {
        roomRepository.delete(room);
    }

    @Override
    public List<Room> searchCredentialsForFloor(Long floorId, String credentialName) {
        return this.roomRepository.findByFloorIdAndCredentialName(floorId, credentialName);
    }
}

