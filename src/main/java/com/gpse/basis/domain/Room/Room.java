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
    private Long number;
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, targetEntity =
            Floor.class)
    @JoinColumn(name = "FLOOR_NUMBER", referencedColumnName = "FLOOR_NUMBER", nullable = false)
    private Floor floor;

    @ElementCollection
    private List<String> doorList = new ArrayList<>();

   // @OneToMany(mappedBy = "room", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
   // private List<Floor> doorList = new ArrayList<>();

    protected Room() {
    }

    public Room(Long roomNumber, Floor floor) {
        this.number = roomNumber;
        this.floor = floor;
    }
    public Floor getFloor() {
        return floor;
    }

    public void setFloor(Floor floor) {
        this.floor = floor;
    }

    public Long getNumber() {
        return number;
    }

    public void setNumber(Long number) {
        this.number = number;
    }


}
