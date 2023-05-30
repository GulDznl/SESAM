package com.gpse.basis.domain.Door;

import com.gpse.basis.domain.Rest.RestDoorController;
import com.gpse.basis.domain.Room.RoomService;
import com.gpse.basis.web.DoorExistException;
import com.gpse.basis.web.cmd.DoorCmd;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class DoorController {

    private DoorService doorService;

    @GetMapping("/doors")
    public String getDoors() {
        RestDoorController restDoorController = new RestDoorController();
        String doors = restDoorController.getDoors();

        return doors;
    }

    @PostMapping("/addDoor")
    public Door addDoor(@RequestBody DoorCmd description) {
        List<String> credentialList = description.getCredentialList();
        String doorName = description.getDoorName();
        String config = description.getConfig();
        RestDoorController restDoorController = new RestDoorController();
        restDoorController.addDoor(doorName, config);

        return doorService.createNewDoor(doorName, credentialList);

    }

    @PostMapping("/doorConfig")
    public String getDoorConfig(@RequestBody String doorName) {
        // Entfernen der Anführungszeichen
        doorName = doorName.substring(1, doorName.length() - 1);
        RestDoorController restDoorController = new RestDoorController();
        String config = restDoorController.getDoorConfig(doorName);
        return config;
    }

}
