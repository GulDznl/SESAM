package com.gpse.basis.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "floor")
public class Floor {

    @ManyToOne(fetch = FetchType.LAZY, targetEntity =
            Building.class)
    @JoinColumn(name="buildingId", referencedColumnName = "building_Id", nullable = false)
    private Building building;

    @Id
    @Column(name = "floor_number")
    private int floorNumber;

    @OneToMany(mappedBy="floor",fetch=FetchType.LAZY,cascade = CascadeType.PERSIST)
    private List<Room> roomList = new ArrayList<>();

    protected Floor(){}

    public Floor(int floorNumber){
        this.floorNumber = floorNumber;
    }
}
