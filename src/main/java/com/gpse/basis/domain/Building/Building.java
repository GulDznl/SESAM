package com.gpse.basis.domain.Building;

import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.RoomGroup.RoomGroup;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Building Klasse repräsentiert ein Gebäude in der Anwendung.
 */
@Entity
@Table
public class Building {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "BUILDING_ID")
    private Long Id;
    @Column(name = "BUILDING_NAME")
    private String name;
    @Column(name = "BUILDING_ADDRESS")
    private String address;

    @Column(name = "BUILDING_OWNER")
    private String owner;
    @OneToMany(mappedBy = "building", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    private List<Floor> floorList = new ArrayList<>();

    public List<RoomGroup> getGroupList() {
        return groupList;
    }

    public void addGroup(RoomGroup group) {
        groupList.add(group);
    }

    @OneToMany(mappedBy="building",fetch=FetchType.LAZY,cascade = CascadeType.PERSIST)
    private List<RoomGroup> groupList = new ArrayList<>();

    protected Building() {

    }

    /**
     * @param name
     * @param address
     * @param owner
     */
    public Building(String name, String address, String owner) {
        this.name = name;
        this.address = address;
        this.owner = owner;
    }

    public Long getId() {
        return Id;
    }

    public void setFloorList(List<Floor> floorList) {
        this.floorList = floorList;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(Long id) {
        Id = id;
    }

    public List<Floor> getFloorList() {
        return floorList;
    }

    public String getOwner() {
        return owner;
    }

    public String getAddress() {
        return address;
    }

    public String getName() {
        return name;
    }
}

