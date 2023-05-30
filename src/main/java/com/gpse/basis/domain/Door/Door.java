package com.gpse.basis.domain.Door;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Building.Floor.Floor;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Room.Room;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table
public class Door {
    @Id
    @Column(name = "DOOR_NAME")
    private String doorName;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, targetEntity =
            Room.class)
    @JoinColumn(name="ROOM_NAME", referencedColumnName = "ROOM_NAME", nullable = true)
    private Room room;

    @ElementCollection
    private List<String> credentialList = new ArrayList<>();

    protected Door() {
    }

    public Door(String doorName, List<String> credentialList) {
        this.doorName = doorName;
        this.credentialList = credentialList;
    }

    public Door(String doorName) {
        this.doorName = doorName;
    }

    public Door(String doorName, Room room, List<String> credentialList) {
        this.doorName = doorName;
    }

    public List<String> getCredentialList() {
        return credentialList;
    }

    public void setCredentialList(List<String> credentialList) {
        this.credentialList = credentialList;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public String getDoorName() {
        return doorName;
    }

    public void setDoorName(String doorName) {
        this.doorName = doorName;
    }
}
