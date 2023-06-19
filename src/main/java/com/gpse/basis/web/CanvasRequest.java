package com.gpse.basis.web;

import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.Canvas.Canvas;

/**
 * This class to send requests from client to server when creating and modifying floorplans.
 */
public class CanvasRequest {

    private Canvas canvas;

    private Floor floor;

    public Canvas getCanvas() {
        return canvas;
    }

    public void setCanvas(Canvas canvas) {
        this.canvas = canvas;
    }
}
