package com.gpse.basis.domain.room_group;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.room.Room;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table
public class RoomGroup {


    public Building getBuilding() {
        return building;
    }

    public void setBuilding(Building building) {
        this.building = building;
    }

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, targetEntity =
            Building.class)
    @JoinColumn(name="BUILDING_ID", referencedColumnName = "BUILDING_ID", nullable = false)
    private Building building;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    private List<Room> roomList = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Column
    private String name;

    protected RoomGroup() {
    }

    public RoomGroup(String name, Building building) {
        this.name = name;
        this.building = building;
    }
    public List<Room> getRoomList() {
        return roomList;
    }

    public void setRoomList(List<Room> roomList) {
        this.roomList = roomList;
    }

    public void addRoomList(Room room) {
        roomList.add(room);

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }



}
