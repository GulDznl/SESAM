package com.gpse.basis.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "building")
public class Building {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "building_id")
    private Long buildingId;
    @Column(name = "building_name")
    private String name;
    @Column(name = "building_address")
    private String address;
    @OneToMany(mappedBy="building",fetch=FetchType.LAZY,cascade = CascadeType.PERSIST)
    private List<Floor> floorList = new ArrayList<>();

    protected Building() {}

    public Building(String name, String address){
        this.name = name;
        this.address = address;
    }
}
