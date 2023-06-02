package com.gpse.basis.domain.RoomGroup;

import com.gpse.basis.domain.Room.Room;
import com.gpse.basis.web.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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
    public List<RoomGroup> getAllGroups() {
        final List<RoomGroup> floors = new ArrayList<>();

        groupRepository.findAll().forEach(floors::add);

        return floors;
    }

    @Override
    public Optional<RoomGroup> getGroupById(Long id) {
        return groupRepository.findById(id);
    }


    @Override
    public RoomGroup createNewGroup(String name) {
        final RoomGroup group = new RoomGroup(name);

        return groupRepository.save(group);
    }

    @Override
    public RoomGroup changeRoomList(String id, List<Room> rooms) {
        RoomGroup group = groupRepository.findById(Long.valueOf(id)).orElseThrow(BadRequestException::new);
        group.setRoomList(rooms);
        return groupRepository.save(group);
    }
}
