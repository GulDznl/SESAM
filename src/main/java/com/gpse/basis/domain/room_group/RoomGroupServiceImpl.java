package com.gpse.basis.domain.room_group;

import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.room.Room;
import com.gpse.basis.web.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomGroupServiceImpl implements RoomGroupService {

    private final RoomGroupRepository groupRepository;

    @Autowired
    public RoomGroupServiceImpl(final RoomGroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }


    @Override
    public Optional<RoomGroup> getGroupById(Long id) {
        return groupRepository.findById(id);
    }


    @Override
    public RoomGroup createNewGroup(String name, Building building) {
        final RoomGroup group = new RoomGroup(name,building);

        return groupRepository.save(group);
    }

    @Override
    public RoomGroup changeRoomList(String id, List<Room> rooms) {
        RoomGroup group = groupRepository.findById(Long.valueOf(id)).orElseThrow(BadRequestException::new);
        group.setRoomList(rooms);
        return groupRepository.save(group);
    }

    @Override
    public RoomGroup addRoomToList(Long id, Room room) {
        RoomGroup group = groupRepository.findById(id).orElseThrow(BadRequestException::new);
        group.addRoomList(room);
        return groupRepository.save(group);
    }
}
