package com.gpse.basis.domain.Building;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller für die Gebäude (Building).
 */
@RestController
@CrossOrigin
@RequestMapping("/api")
public class BuildingController {
    private BuildingService service;

    @Autowired
    public BuildingController(BuildingService service) {
        this.service = service;
    }
    /**
     * Zeigt alle Gebäude an.
     *
     * @return Eine Liste aller Gebäude
     */
    @GetMapping("/buildings")
    public List<Building> showBuildingList() {
        List<Building> buildings = service.getBuildingList();
        return buildings;
    }
}
