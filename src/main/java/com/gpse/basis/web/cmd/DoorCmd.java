package com.gpse.basis.web.cmd;

import com.gpse.basis.domain.Credentials.Credential;

import java.util.List;

/**
 * Klasse zum erstellen und editieren von Türen. {@link com.gpse.basis.domain.Door.Door}
 */
public class DoorCmd {
    private String doorName;
    private String config;

    private String room;

    private List<Credential> credentialList;

    public String getDoorName() {
        return doorName;
    }

    public List<Credential> getCredentialList() {
        return credentialList;
    }

    public void setCredentialList(List<Credential> credentialList) {
        this.credentialList = credentialList;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public void setDoorName(String doorName) {
        this.doorName = doorName;
    }

    public String getConfig() {
        return config;
    }

    public void setConfig(String config) {
        this.config = config;
    }

    public String getRoom() {
        return this.room;
    }
}
