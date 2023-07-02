package com.gpse.basis.domain.Room;

import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Building.Floor.FloorService;
import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.Door.Door;
import com.gpse.basis.domain.Door.DoorService;
import com.gpse.basis.web.RoomExistException;
import com.gpse.basis.web.cmd.RoomCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class RoomController {
    private RoomService roomService;
    private FloorService floorService;

    private DoorService doorService;

    @Autowired
    public RoomController(RoomService roomService, FloorService floorService, DoorService doorService) {
        this.roomService = roomService;
        this.floorService = floorService;
        this.doorService = doorService;
    }

    @PostMapping("/addRoom")
    public Room addRoom(@RequestBody RoomCmd roomCmd) throws RoomExistException {
        String name = roomCmd.getRoomName().toUpperCase();
        Floor floor = floorService.getFloorById(Long.valueOf(roomCmd.getFloor())).get();
        return roomService.createNewRoom(name, floor);
    }

    @PostMapping("/addDoorToRoom")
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

    @PostMapping("/deleteDoorFromRoom")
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

    @GetMapping("/getRoom")
    public Room getRoomByName(@RequestParam String name) {
        return this.roomService.getRoomByRoomName(name.toUpperCase()).get();
    }

    /**
     * This method return all rooms, that have doors configured with a credential
     * holding the given credential name.
     *
     * @param floorId The floor to search the rooms for.
     * @param credentialName The name of the credential to search.
     * @return the rooms, that have doors configured with a credential
     *  holding the given credential name.
     */
    @GetMapping("/searchCredentials")
    public List<Room> searchCredentials(@RequestParam Long floorId, @RequestParam String credentialName) {
        return this.roomService.searchCredentialsForFloor(floorId, credentialName);
    }

}
