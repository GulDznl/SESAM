package com.gpse.basis.web.cmd;

import java.util.List;

public class RoomCmd {
    private String roomName;
    private String floor;

    private List<String> doorList;

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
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