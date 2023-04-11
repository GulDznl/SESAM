package com.gpse.basis.domain.Building;

import com.gpse.basis.domain.Building.Floor.Floor;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table
public class Building {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="BUILDING_ID")
    private Long Id;
    @Column(name="BUILDING_NAME")
    private String name;
    @Column(name = "BUILDING_ADDRESS")
    private String address;

    @Column(name="BUILDING_OWNER")
    private String owner;
    @OneToMany(mappedBy="building",fetch=FetchType.LAZY,cascade = CascadeType.PERSIST)
    private List<Floor> floorList = new ArrayList<>();

    protected Building() {}

    public Building(String name, String address, String owner){
        this.name = name;
        this.address = address;
        this.owner = owner;
    }
}
