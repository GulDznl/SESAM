package com.gpse.basis.domain.Room;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.gpse.basis.domain.Building.Floor.Floor;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table
public class Room {
    @Id
    @Column(name = "ROOM_NUMBER")
    private Long roomNumber;
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, targetEntity =
            Floor.class)
    @JoinColumn(name = "FLOOR_ID", referencedColumnName = "FLOOR_ID", nullable = false)
    private Floor floor;

    @ElementCollection
    private List<String> doorList = new ArrayList<>();

   // @OneToMany(mappedBy = "room", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
   // private List<Floor> doorList = new ArrayList<>();

    public List<String> getDoorList() {
        return doorList;
    }

    public void setDoorList(List<String> doorList) {
        this.doorList = doorList;
    }

    public void addDoor(String door) {
        this.doorList.add(door);
    }

    protected Room() {
    }

    public Room(Long roomNumber, Floor floor) {
        this.roomNumber = roomNumber;
        this.floor = floor;
    }
    public Floor getFloor() {
        return floor;
    }

    public void setFloor(Floor floor) {
        this.floor = floor;
    }

    public Long getNumber() {
        return roomNumber;
    }

    public void setNumber(Long roomNumber) {
        this.roomNumber = roomNumber;
    }


}
