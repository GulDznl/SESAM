package com.gpse.basis.web.cmd;

import com.gpse.basis.domain.Building.Floor.Floor;

public class RoomCmd {
    private String roomNumber;
    private String floor;

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getFloor() {
        return floor;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }
}