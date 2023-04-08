package com.gpse.basis.domain;

import jakarta.persistence.*;

@Entity
@Table
public class Room {
    @Id
    @Column(name = "ROOMNUMBER")
    private int roomNumber;
    @ManyToOne(fetch = FetchType.LAZY, targetEntity =
            Floor.class)
    @JoinColumn(name="floorNumber", referencedColumnName = "floor_number", nullable = false)
    private Floor floor;

    protected Room(){}

    public Room(int roomNumber,Floor floor){
        this.roomNumber = roomNumber;
        this.floor = floor;
    }
}
