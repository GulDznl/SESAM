package com.gpse.basis.web.cmd;

import com.gpse.basis.domain.Building.Floor.Floor;

import java.util.List;

public class RoomCmd {
    private String number;
    private String floor;

    private List<String> doorList;

    public String getRoomNumber() {
        return number;
    }

    public void setRoomNumber(String roomNumber) {
        this.number = roomNumber;
    }

    public String getFloor() {
        return floor;
    }

    public List<String> getDoorList() {
        return doorList;
    }

    public void setDoorList(List<String> doorList) {
        this.doorList = doorList;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }
}