package com.gpse.basis.domain.Room;

import com.gpse.basis.domain.Building.Floor.FloorService;
import com.gpse.basis.domain.Credentials.CredentialService;
import com.gpse.basis.domain.Room.Room;
import com.gpse.basis.domain.Room.RoomService;
import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.web.RoomExistException;
import com.gpse.basis.web.cmd.DoorCmd;
import com.gpse.basis.web.cmd.RoomCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class RoomController {
    private RoomService roomService;
    private FloorService floorService;

    @Autowired
    public RoomController(RoomService roomService, FloorService floorService) {
        this.roomService = roomService;
        this.floorService = floorService;
    }

    @PostMapping("/addRoom")
    public Room addRoom(@RequestBody RoomCmd roomCmd) throws RoomExistException {
        Long name = Long.valueOf(roomCmd.getRoomNumber());
        Floor floor = floorService.getFloorById(Long.valueOf(roomCmd.getFloor())).get();
        return roomService.createNewRoom(name, floor);
    }
    @PostMapping("/addDoorToRoom")
    public void addDoor(@RequestBody RoomCmd roomCmd) {
        System.out.println(roomCmd);
        Long roomNumber = Long.valueOf(roomCmd.getRoomNumber());
        System.out.println(roomCmd.getRoomNumber());
        Optional<Room> room = roomService.getRoomById(roomNumber);
        room.get().setDoorList(roomCmd.getDoorList());
        roomService.updateRoom(room);
    }
}
