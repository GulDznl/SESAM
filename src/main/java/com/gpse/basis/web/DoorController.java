package com.gpse.basis.web;

import com.gpse.basis.domain.Rest.RestDoorController;
import com.gpse.basis.web.cmd.DoorCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class DoorController {

    @GetMapping("/doors")
    public String getDoors() {
        RestDoorController restDoorController = new RestDoorController();
        String doors = restDoorController.getDoors();

        return doors;
    }

    @PostMapping("/addDoor")
    public void addDoor(@RequestBody DoorCmd description) {
        String doorName = description.getDoorName();
        String config = description.getConfig();
        RestDoorController restDoorController = new RestDoorController();
        restDoorController.addDoor(doorName, config);
    }

}
