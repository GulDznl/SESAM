package com.gpse.basis.web;

import com.gpse.basis.domain.Rest.GetRoomsController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class RoomsController {

    @GetMapping("/rooms")
    public String getRooms() {
        GetRoomsController getRoomsController = new GetRoomsController();
        String rooms = getRoomsController.getRooms();

        return rooms;
    }
}
