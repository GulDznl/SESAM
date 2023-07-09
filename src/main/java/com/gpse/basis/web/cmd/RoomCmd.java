package com.gpse.basis.web.cmd;

import com.gpse.basis.domain.door.Door;
import com.gpse.basis.domain.room_group.RoomGroup;

import java.util.List;

/**
 * Klasse zum erstellen und editieren von Räumen. {@link com.gpse.basis.domain.room.Room}
 */
public class RoomCmd {
    private String roomName;

    private String newName;
    private String floor;

    private Door deletedDoor;

    private List<Door> doorList;
    private List<RoomGroup> groupList;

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

    public List<RoomGroup> getGroupList() {
        return groupList;
    }

    public void setGroupList(List<RoomGroup> groupList) {
        this.groupList = groupList;
    }
}
