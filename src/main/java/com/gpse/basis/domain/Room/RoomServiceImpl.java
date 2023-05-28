package com.gpse.basis.domain.Room;

import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.web.RoomExistException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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

    @Override
    public Optional<Room> getRoomById(Long id) {
        return roomRepository.findById(id);
    }

    @Override
    public Room createNewRoom(Long roomNumber, Floor floor) throws RoomExistException {
        final Room room = new Room(roomNumber, floor);
        if (roomRepository.findById(roomNumber).isPresent()) {
            throw new RoomExistException();
        }
        return roomRepository.save(room);
    }

    @Override
    public void updateRoom(Optional<Room> room) {
        roomRepository.save(room.get());
    }
}
