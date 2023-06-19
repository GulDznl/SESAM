package com.gpse.basis.web;

import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Building.Floor.Floor;

/**
 * This class to send requests from client to server when creating and modifying floorplans.
 */
public class CanvasRequest {

    private String canvas;

    private Floor floor;

    public String getCanvas() {
        return canvas;
    }

    public void setCanvas(String canvas) {
        this.canvas = canvas;
    }

    public Floor getFloor() {
        return floor;
    }

    public void setFloor(Floor floor) {
        this.floor = floor;
    }
}
