package com.gpse.basis.web.cmd;

import java.util.ArrayList;

public class CredentialMappingCmd {
    String title;

    public ArrayList<CredentialCmd> getCredentials() {
        return credentials;
    }

    public void setCredentials(ArrayList<CredentialCmd> credentials) {
        this.credentials = credentials;
    }

    ArrayList<CredentialCmd> credentials = new ArrayList<>();

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
