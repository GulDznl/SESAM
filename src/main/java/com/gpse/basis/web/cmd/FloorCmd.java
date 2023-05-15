package com.gpse.basis.web.cmd;

import com.gpse.basis.domain.Building.Building;

public class FloorCmd {
    private Long floorNumber;
    private Building building;

    public Long getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(Long floorNumber) {
        this.floorNumber = floorNumber;
    }

    public Building getBuilding() {
        return building;
    }

    public void setBuilding(Building building) {
        this.building = building;
    }
}