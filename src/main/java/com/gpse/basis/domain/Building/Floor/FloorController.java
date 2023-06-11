package com.gpse.basis.domain.Building.Floor;

import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.Building.Floor.FloorService;
import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.web.cmd.FloorCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class FloorController {
    private FloorService floorService;

    @PostMapping("/addFloor")
    @Secured("EDITOR")
    public Floor addFloor(@RequestBody FloorCmd floorCmd) {
        Long name = floorCmd.getFloorNumber();
        Building building = floorCmd.getBuilding();
        return floorService.createNewFloor(name, building);
    }

}
