package com.gpse.basis.domain.Building.Floor;

import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Room.Room;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table
public class Floor {

    @ManyToOne(fetch = FetchType.LAZY, targetEntity =
            Building.class)
    @JoinColumn(name="BUILDING_ID", referencedColumnName = "BUILDING_ID", nullable = false)
    private Building building;

    @Id
    @Column(name = "FLOOR_NUMBER")
    private Long number;

    @OneToMany(mappedBy="floor",fetch=FetchType.LAZY,cascade = CascadeType.PERSIST)
    private List<Room> roomList = new ArrayList<>();

    protected Floor(){}

    public Floor( Long floorNumber, Building building){
        this.number = floorNumber;
        this.building = building;
    }
}
