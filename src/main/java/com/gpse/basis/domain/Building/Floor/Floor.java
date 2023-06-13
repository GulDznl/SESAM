package com.gpse.basis.domain.Building.Floor;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Room.Room;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Floor Klasse repräsentiert ein Stockwerk in der Anwendung.
 */
@Entity
@Table
public class Floor {

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, targetEntity =
            Building.class)
    @JoinColumn(name = "BUILDING_ID", referencedColumnName = "BUILDING_ID", nullable = false)
    private Building building;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FLOOR_ID")
    private Long id;

    @Column
    private Long number;

    @OneToMany(mappedBy = "floor", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    private List<Room> roomList = new ArrayList<>();

    protected Floor() {
    }

    public Floor(Long floorNumber, Building building) {
        this.number = floorNumber;
        this.building = building;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Room> getRoomList() {
        return roomList;
    }

    public Building getBuilding() {
        return building;
    }

    public void setBuilding(Building building) {
        this.building = building;
    }

    public void setRoomList(List<Room> roomList) {
        this.roomList = roomList;
    }

    public Long getNumber() {
        return number;
    }

    public void setNumber(Long number) {
        this.number = number;
    }
}

