package com.gpse.basis.domain.Room;

import com.gpse.basis.domain.Building.Floor.Floor;
import jakarta.persistence.*;

@Entity
@Table
public class Room {
    @Id
    @Column(name = "ROOM_NUMBER")
    private Long number;
    @ManyToOne(fetch = FetchType.LAZY, targetEntity =
            Floor.class)
    @JoinColumn(name="FLOOR_NUMBER", referencedColumnName = "FLOOR_NUMBER", nullable = false)
    private Floor floor;

    protected Room(){}

    public Room(Long roomNumber,Floor floor){
        this.number = roomNumber;
        this.floor = floor;
    }
}
