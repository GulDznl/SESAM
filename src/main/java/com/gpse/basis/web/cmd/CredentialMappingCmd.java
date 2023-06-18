package com.gpse.basis.web.cmd;

import java.util.ArrayList;

public class CredentialMappingCmd {
    String title;

    public ArrayList<Long> getCredentials() {
        return credentialIDs;
    }

    public void setCredentials(ArrayList<Long> credentials) {
        this.credentialIDs = credentials;
    }

    ArrayList<Long> credentialIDs = new ArrayList<>();

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
