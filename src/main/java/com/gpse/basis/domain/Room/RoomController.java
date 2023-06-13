package com.gpse.basis.domain.Room;

import com.gpse.basis.domain.Building.Floor.FloorService;
import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.Door.Door;
import com.gpse.basis.domain.Door.DoorService;
import com.gpse.basis.web.RoomExistException;
import com.gpse.basis.web.cmd.RoomCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controller für die Räume.
 */
@RestController
@CrossOrigin
@RequestMapping("/api")
public class RoomController {
    private RoomService roomService;
    private FloorService floorService;

    private DoorService doorService;

    /**
     * Konstrukter für den Controller.
     * @param roomService
     * @param floorService
     * @param doorService
     */
    @Autowired
    public RoomController(RoomService roomService, FloorService floorService, DoorService doorService) {
        this.roomService = roomService;
        this.floorService = floorService;
        this.doorService = doorService;
    }

    /**
     * Fügt einem Stockwerk einen Raum hinzu.
     * @param roomCmd
     * @return Der erstellte Raum
     * @throws RoomExistException
     */
    @PostMapping("/addRoom")
    @Secured("EDITOR")
    public Room addRoom(@RequestBody RoomCmd roomCmd) throws RoomExistException {
        String name = roomCmd.getRoomName().toUpperCase();
        Floor floor = floorService.getFloorById(Long.valueOf(roomCmd.getFloor())).get();
        return roomService.createNewRoom(name, floor);
    }

    /**
     * Fügt einem Raum eine Tür hinzu.
     * @param roomCmd
     */
    @PostMapping("/addDoorToRoom")
    @Secured("EDITOR")
    public void addDoorToRoom(@RequestBody RoomCmd roomCmd) {
        List<Door> doorList = roomCmd.getDoorList();
        String roomName = roomCmd.getRoomName();
        Optional<Room> room = roomService.getRoomByRoomName(roomName);
        room.get().setDoorList(doorList);
        roomService.updateRoom(room);
        for (Door door : doorList) {
            final Door newDoor = doorService.getDoor(door.getDoorName());
            newDoor.setRoom(room.get());
            newDoor.setUsed(true);
            doorService.updateDoor(Optional.of(newDoor));
        }
    }

    /**
     * Entfernt eine Tür eines Raumes.
     * @param roomCmd
     */
    @PostMapping("/deleteDoorFromRoom")
    @Secured("EDITOR")
    public void deleteDoorFromRoom(@RequestBody RoomCmd roomCmd) {
        List<Door> doorList = roomCmd.getDoorList();
        String roomName = roomCmd.getRoomName();
        Optional<Room> room = roomService.getRoomByRoomName(roomName);
        room.get().setDoorList(doorList);
        roomService.updateRoom(room);
        final Door newDoor = doorService.getDoor(roomCmd.getDeletedDoor().getDoorName());
        newDoor.setRoom(null);
        newDoor.setUsed(false);
        doorService.updateDoor(Optional.of(newDoor));
    }
}

