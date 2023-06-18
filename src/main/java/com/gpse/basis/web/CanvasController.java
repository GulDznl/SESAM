package com.gpse.basis.web;

import com.gpse.basis.domain.Canvas.Canvas;
import com.gpse.basis.domain.Canvas.CanvasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api/canvas")
public class CanvasController {

    private CanvasService service;

    @Autowired
    public CanvasController(CanvasService service) {

        this.service = service;
    }

    /**
     * This method saves the given canvas to the database
     * @param canvasString
     * @return the created canvas.
     */
    @PostMapping("/state")
    public Canvas createCanvas(@RequestBody String canvasString) {

        // Save the received canvas to the database
        Canvas canvas = this.service.createCanvas(canvasString);

        return canvas;
    }
}
