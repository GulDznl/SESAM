package com.gpse.basis.web.controller;

import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Building.floor.Floor;
import com.gpse.basis.domain.Building.floor.FloorService;
import com.gpse.basis.web.cmd.FloorCmd;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

/**
 * Controller für die Stockwerke (Floors).
 */
@RestController
@CrossOrigin
@RequestMapping("/api")
public class FloorController {
    private FloorService floorService;

    /**
     * Erstellt ein neues Stockwerk.
     *
     * @param floorCmd
     * @return Einen Floor
     */
    @PostMapping("/addFloor")
    @Secured("EDITOR")
    public Floor addFloor(@RequestBody FloorCmd floorCmd) {
        Long name = floorCmd.getFloorNumber();
        Building building = floorCmd.getBuilding();
        return floorService.createNewFloor(name, building);
    }
}

