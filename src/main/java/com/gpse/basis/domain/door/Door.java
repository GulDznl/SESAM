package com.gpse.basis.domain.door;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.gpse.basis.domain.credentials.Credential;
import com.gpse.basis.domain.room.Room;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Door Klasse repräsentiert eine Tür in der Anwendung.
 */
@Entity
@Table
public class Door {
    @Id
    @Column(name = "DOOR_NAME")
    private String doorName;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, targetEntity =
            Room.class)
    @JoinColumn(name = "ROOM_NAME", referencedColumnName = "ROOM_NAME", nullable = true)
    private Room room;

    @ManyToMany(fetch = FetchType.LAZY, targetEntity =
            Credential.class)
    @JoinColumn(name = "NAME", referencedColumnName = "ROOM_NAME", nullable = true)
    private List<Credential> credentialList = new ArrayList<>();

    @Column
    private Boolean used;

    protected Door() {
    }

    /**
     * Konstruktor, wenn man eine neue Tür erstellt.
     * @param doorName
     * @param credentialList
     */
    public Door(String doorName, List<Credential> credentialList) {
        this.doorName = doorName;
        this.credentialList = credentialList;
        this.used = false;
    }

    public Boolean getUsed() {
        return used;
    }

    public void setUsed(Boolean used) {
        this.used = used;
    }

    public List<Credential> getCredentialList() {
        return credentialList;
    }

    public void setCredentialList(List<Credential> credentialList) {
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
