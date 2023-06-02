package com.gpse.basis.web;


import com.gpse.basis.domain.Room.Room;
import com.gpse.basis.domain.Room.RoomService;
import com.gpse.basis.domain.RoomGroup.RoomGroup;
import com.gpse.basis.domain.RoomGroup.RoomGroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class RoomGroupController {
    private final RoomGroupService roomGroupService;
    private final RoomService roomService;

    @Autowired
    public RoomGroupController(RoomGroupService roomGroupService, RoomService roomService) {
        this.roomService = roomService;
        this.roomGroupService = roomGroupService;
    }

    @GetMapping("/groups")
    public List<RoomGroup> showGroupList() {
        return roomGroupService.getAllGroups();
    }

    @GetMapping("/mappings/{id:\\d+}")
    public List<Room> showRoomList(@PathVariable("id") final Long id) {
        if (roomGroupService.getGroupById(id).isPresent()) {
            return roomGroupService.getGroupById(id).get().getRoomList();
        } else {
            throw new BadRequestException();
        }
    }

    @PostMapping("/newGroup")
    public RoomGroup store(@RequestBody String name) {
        return roomGroupService.createNewGroup(name);

    }

    @PutMapping("/mappings/{id:\\d+}")
    public RoomGroup updateRoomList(@PathVariable("id") String id, @RequestBody ArrayList<Long> newRoomIDs) {

        int length = newRoomIDs.size();
        List<Room> credList = new ArrayList<>();
        for (int i = 0; i < length; i++) {
            credList.add(roomService.getRoomById(newRoomIDs.get(i)).orElseThrow(BadRequestException::new));
        }

        return roomGroupService.changeRoomList(id, credList);
    }

}
