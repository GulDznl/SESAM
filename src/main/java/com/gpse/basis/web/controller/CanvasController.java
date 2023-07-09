package com.gpse.basis.web.controller;

import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Building.BuildingService;
import com.gpse.basis.domain.Building.floor.FloorService;
import com.gpse.basis.domain.canvas.Canvas;
import com.gpse.basis.domain.canvas.CanvasService;
import com.gpse.basis.web.CanvasRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api/canvas")
public class CanvasController {

    private CanvasService canvasService;
    private BuildingService buildingService;

    @Autowired
    public CanvasController(CanvasService canvasService, BuildingService buildingService, FloorService floorService) {
        this.canvasService = canvasService;
        this.buildingService = buildingService;
    }

    /**
     * This method saves the given canvas to the database
     * @param canvasString
     * @return the created canvas.
     */
    @PostMapping("/state")
    public Canvas createCanvas(@RequestBody CanvasRequest canvasRequest) {

        // Save the received canvas to the database
        Canvas canvas = this.canvasService.createCanvas(canvasRequest.getCanvas());

        return canvas;
    }

    /**
     * This method returns all existing buildings.
     * @return all existing buildings.
     */
    @GetMapping("/buildings")
    public List<Building> getAllBuildings() {
        return buildingService.getBuildingList();
    }


    /**
     * This method return the floorplan of a given floor.
     * @param floorId The ID of the floor to fetch the floorplan for.
     * @return The floorplan of the floor.
     */
    @GetMapping("/state/{id:\\d+}")
    public Canvas getCanvasState(@PathVariable("id") final Long floorId) {

        // Fetch the saved canvas state from the database
        Canvas canvas = this.canvasService.getCanvasByFloorId(floorId);

        return canvas;
    }

}
