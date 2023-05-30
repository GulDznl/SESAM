package com.gpse.basis.web.cmd;

import java.util.List;

public class DoorCmd {
    private String doorName;
    private String config;

    private String room;

    private List<String> credentialList;

    public String getDoorName() {
        return doorName;
    }

    public List<String> getCredentialList() {
        return credentialList;
    }

    public void setCredentialList(List<String> credentialList) {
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