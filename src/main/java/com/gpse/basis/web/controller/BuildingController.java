package com.gpse.basis.web.controller;

import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Building.BuildingService;
import com.gpse.basis.domain.room.Room;
import com.gpse.basis.domain.room_group.RoomGroup;
import com.gpse.basis.web.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controller für die Gebäude (Building).
 */
@RestController
@CrossOrigin
@RequestMapping("/api")
public class BuildingController {
    private final BuildingService service;

    @Autowired
    public BuildingController(BuildingService service) {
        this.service = service;
    }
    /**
     * Zeigt alle Gebäude an.
     *
     * @return Eine Liste aller Gebäude
     */
    @GetMapping("/buildings")
    public List<Building> showBuildingList() {
        return service.getBuildingList();
    }

    @GetMapping("/buildings/{id:\\d+}/groups")
    public List<RoomGroup> showGroupsInBuilding(@PathVariable("id") final Long id) {
        Optional<List<RoomGroup>> groups= service.getGroupsInBuilding(id);
        if(groups.isPresent()) {
//            for(RoomGroup t: groups.get()){
//                System.out.println(t.getNum());
//            }
            return groups.get();
        }else{
            throw new BadRequestException();
        }
    }
    @GetMapping("/roomsInBuilding/{id:\\d+}")
    public List<Room> showRoomsInBuilding(@PathVariable("id") final Long id) {

        Optional<List<Room>> rooms= service.getRoomsInBuilding(id);
        if(rooms.isPresent()) {
//            for(Room t: rooms.get()){
//                System.out.println(t.getNumber());
//            }
            return rooms.get();
        }else{
            throw new BadRequestException();
        }
    }
}
