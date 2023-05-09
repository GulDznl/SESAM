package com.gpse.basis.web;

import com.gpse.basis.domain.Rest.RestRoomsController;
import com.gpse.basis.web.cmd.RoomCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class RoomsController {

    @GetMapping("/rooms")
    public String getRooms() {
        RestRoomsController restRoomsController = new RestRoomsController();
        String rooms = restRoomsController.getRooms();

        return rooms;
    }

    @PostMapping("/addRoom")
    public void addRoom(@RequestBody RoomCmd description) {
        String roomName = description.getRoomName();
        String config = description.getConfig();
        RestRoomsController restRoomsController = new RestRoomsController();
        restRoomsController.addRoom(roomName, config);
    }

}
