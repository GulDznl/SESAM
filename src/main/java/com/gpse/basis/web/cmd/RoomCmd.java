package com.gpse.basis.web.cmd;

import com.gpse.basis.domain.Building.Floor.Floor;

public class RoomCmd {
    private Long roomNumber;
    private Floor floor;

    public Long getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(Long roomNumber) {
        this.roomNumber = roomNumber;
    }

    public Floor getFloor() {
        return floor;
    }

    public void setFloor(Floor floor) {
        this.floor = floor;
    }
}