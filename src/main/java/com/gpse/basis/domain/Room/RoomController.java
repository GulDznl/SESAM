package com.gpse.basis.domain.Room;

import com.gpse.basis.domain.Room.Room;
import com.gpse.basis.domain.Room.RoomService;
import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.web.cmd.RoomCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class RoomController {
    private RoomService roomService;

    @PostMapping("/addRoom")
    public Room addRoom(@RequestBody RoomCmd roomCmd) {
        Long name = roomCmd.getRoomNumber();
        Floor floor = roomCmd.getFloor();
        return roomService.createNewRoom(name, floor);
    }

}
