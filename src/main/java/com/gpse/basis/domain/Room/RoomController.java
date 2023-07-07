package com.gpse.basis.domain.Room;

import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Building.Floor.FloorService;
import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.Door.Door;
import com.gpse.basis.domain.Door.DoorService;
import com.gpse.basis.domain.RoomGroup.RoomGroup;
import com.gpse.basis.domain.RoomGroup.RoomGroupService;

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

    private RoomGroupService roomGroupService;

    private DoorService doorService;

    /**
     * Konstrukter für den Controller.
     * @param roomService
     * @param floorService
     * @param doorService
     */
    @Autowired
    public RoomController(RoomService roomService, FloorService floorService, DoorService doorService, RoomGroupService roomGroupService) {
        this.roomService = roomService;
        this.floorService = floorService;
        this.doorService = doorService;
        this.roomGroupService = roomGroupService;
    }

    /**
     * Verändert die Daten eines Raumes
     * @param roomCmd
     * @throws RoomExistException
     */
    @PostMapping("/changeRoom")
    public void changeRoom(@RequestBody RoomCmd roomCmd) throws RoomExistException {
        if (roomService.getRoomByRoomName(roomCmd.getNewName()).isPresent()
                && !roomService.getRoomByRoomName(roomCmd.getNewName()).get().getName().equals(roomCmd.getRoomName())) {
            throw new RoomExistException();
        }
        Room room = roomService.getRoomByRoomName(roomCmd.getRoomName()).get();
        List <Door> doorList = roomCmd.getDoorList();
        // entfernt die referenz der alten Tür
        for (Door doorElement : room.getDoorList()) {
            final Door newDoor = doorService.getDoor(doorElement.getDoorName());
            newDoor.setRoom(null);
            doorService.updateDoor(Optional.of(newDoor));
        }
        //doorService.updateDoor(Optional.of(door));
        roomService.deleteRoom(roomService.getRoomByRoomName(roomCmd.getRoomName()).get());
        Room changedRoom = new Room(roomCmd.getNewName(),
                floorService.getFloorById(Long.valueOf(roomCmd.getFloor())).get());
        changedRoom.setDoorList(room.getDoorList());
        roomService.updateRoom(Optional.of(changedRoom));
        //aktualisiert die referenz für den neuen Raum
        for (Door doorElement : room.getDoorList()) {
            final Door newDoor = doorService.getDoor(doorElement.getDoorName());
            newDoor.setRoom(changedRoom);
            newDoor.setUsed(true);
            doorService.updateDoor(Optional.of(newDoor));
        }
    }

    /**
     * Fügt einem Stockwerk einen Raum hinzu.
     * @param roomCmd
     * @return Der erstellte Raum
     * @throws RoomExistException
     */
    @PostMapping("/addRoom")
//    @Secured("EDITOR")
    public Room addRoom(@RequestBody RoomCmd roomCmd) throws RoomExistException {

        String name = roomCmd.getRoomName().toUpperCase();
        Floor floor = floorService.getFloorById(Long.valueOf(roomCmd.getFloor())).get();
        Room newRoom = roomService.createNewRoom(name, floor);
        if(roomCmd.getGroupList() != null){
            for(RoomGroup group: roomCmd.getGroupList()){
                roomGroupService.addRoomToList(group.getId(),newRoom);
            }
        }
        return newRoom;
    }

    /**
     * Löscht einen Raum
     * @param roomCmd
     */
    @PostMapping("/deleteRoom")
    public void deleteDoor(@RequestBody RoomCmd roomCmd) {
        System.out.print(roomCmd.getRoomName());
        Room room = roomService.getRoomByRoomName(roomCmd.getRoomName()).get();
        List <Door> doorList = roomCmd.getDoorList();
        // entfernt die referenz der alten Tür
        for (Door doorElement : room.getDoorList()) {
            final Door newDoor = doorService.getDoor(doorElement.getDoorName());
            newDoor.setRoom(null);
            doorService.updateDoor(Optional.of(newDoor));
        }


        roomService.deleteRoom(room);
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

        List<Room> result = this.roomService.searchCredentialsForFloor(floorId, credentialName);

        System.out.println("\n");
        System.out.println("--------------------------------------------");
        System.out.println(floorId);
        System.out.println("\n");
        System.out.println(credentialName);
        System.out.println("\n");
        System.out.println(result.get(0));
        System.out.println("\n");
        System.out.println(result.get(0).getName());
        System.out.println("--------------------------------------------");
        System.out.println("\n");

        return result;
    }

}

