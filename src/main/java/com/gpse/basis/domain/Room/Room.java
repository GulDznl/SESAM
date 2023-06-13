package com.gpse.basis.domain.Room;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.Door.Door;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Klasse Room repräsentiert einen Raum in der Anwendung.
 */
@Entity
@Table
public class Room {
    @Id
    @Column(name = "ROOM_NAME")
    private String roomName;
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, targetEntity =
            Floor.class)
    @JoinColumn(name = "FLOOR_ID", referencedColumnName = "FLOOR_ID", nullable = false)
    private Floor floor;

    @OneToMany(mappedBy = "room", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    private List<Door> doorList = new ArrayList<>();

   // @OneToMany(mappedBy = "room", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
   // private List<Floor> doorList = new ArrayList<>();

    protected Room() {
    }

    public Room(String roomName, Floor floor) {
        this.roomName = roomName;
        this.floor = floor;
    }

    public List<Door> getDoorList() {
        return doorList;
    }

    public void setDoorList(List<Door> doorList) {
        this.doorList = doorList;
    }

    public void addDoor(Door door) {
        this.doorList.add(door);
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }
    public Floor getFloor() {
        return floor;
    }

    public void setFloor(Floor floor) {
        this.floor = floor;
    }

    public String getName() {
        return roomName;
    }

    public void setNumber(String roomName) {
        this.roomName = roomName;
    }


}

