package com.gpse.basis.web.controller;


import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Building.BuildingService;
import com.gpse.basis.domain.room.Room;
import com.gpse.basis.domain.room.RoomService;
import com.gpse.basis.domain.room_group.RoomGroup;
import com.gpse.basis.domain.room_group.RoomGroupService;
import com.gpse.basis.web.BadRequestException;
import com.gpse.basis.web.cmd.RoomGroupCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class RoomGroupController {
    private final RoomGroupService roomGroupService;
    private final RoomService roomService;
    private final BuildingService buildingService;

    @Autowired
    public RoomGroupController(RoomGroupService roomGroupService, RoomService roomService,BuildingService buildingService) {
        this.roomService = roomService;
        this.roomGroupService = roomGroupService;
        this.buildingService = buildingService;
    }

    @GetMapping("/allGroups/{id:\\d+}")
    public List<RoomGroup> showGroupList(@PathVariable("id") final Long id) {
if(buildingService.getGroupsInBuilding(id).isPresent()) {
    return buildingService.getGroupsInBuilding(id).get();
}else{
    throw new BadRequestException();
}
    }

    @GetMapping("/groups/{id:\\d+}")
    public List<Room> showRoomList(@PathVariable("id") final Long id) {
        if (roomGroupService.getGroupById(id).isPresent()) {
            return roomGroupService.getGroupById(id).get().getRoomList();
        } else {
            throw new BadRequestException();
        }
    }

    @PostMapping("/newGroup")
    public RoomGroup store(@RequestBody RoomGroupCmd cmd) {
Optional<Building> building = buildingService.getBuildingById(cmd.getBuildingID());
        if(building.isPresent()){
            RoomGroup group = roomGroupService.createNewGroup(cmd.getName(),building.get());
            building.get().addGroup(group);
        return group;
        } else {
            throw new BadRequestException();
        }
    }

    @PutMapping("/groups/{id:\\d+}")
    public RoomGroup updateRoomList(@PathVariable("id") String id, @RequestBody ArrayList<String> newRoomIDs) {

        int length = newRoomIDs.size();
        List<Room> credList = new ArrayList<>();
        for (String newRoomID : newRoomIDs) {
            credList.add(roomService.getRoomByRoomName(newRoomID).orElseThrow(BadRequestException::new));
        }

        return roomGroupService.changeRoomList(id, credList);
    }

}
