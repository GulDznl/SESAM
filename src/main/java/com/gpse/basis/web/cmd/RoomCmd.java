package com.gpse.basis.web.cmd;

import com.gpse.basis.domain.Door.Door;

import java.util.List;

/**
 * Klasse zum erstellen und editieren von Räumen. {@link com.gpse.basis.domain.Room.Room}
 */
public class RoomCmd {
    private String roomName;

    private String newName;
    private String floor;

    private Door deletedDoor;

    private List<Door> doorList;

    public Door getDeletedDoor() {
        return deletedDoor;
    }

    public void setDeletedDoor(Door deletedDoor) {
        this.deletedDoor = deletedDoor;
    }

    public String getNewName() {
        return newName;
    }

    public void setNewName(String newName) {
        this.newName = newName;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getFloor() {
        return floor;
    }

    public List<Door> getDoorList() {
        return doorList;
    }

    public void setDoorList(List<Door> doorList) {
        this.doorList = doorList;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }
}
