package com.gpse.basis.web;

import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Building.BuildingService;
import com.gpse.basis.domain.Building.Floor.FloorService;
import com.gpse.basis.domain.Canvas.Canvas;
import com.gpse.basis.domain.Canvas.CanvasService;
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
        Canvas canvas = this.canvasService.createCanvas(canvasRequest.getCanvas(), canvasRequest.getFloor());

        return canvas;
    }

    @GetMapping("/buildings")
    public List<Building> getAllBuildings() {
        return buildingService.getBuildingList();
    }
}
