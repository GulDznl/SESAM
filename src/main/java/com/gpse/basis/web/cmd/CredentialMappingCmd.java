package com.gpse.basis.web.cmd;

import java.util.ArrayList;

/**
 * Klasse zum erstellen und editieren von CredentialMappings.
 * {@link com.gpse.basis.domain.credential_mapping.CredentialMapping}
 */
public class CredentialMappingCmd {
    String title;

    ArrayList<Long> credentialIDs = new ArrayList<>();

    public ArrayList<Long> getCredentials() {
        return credentialIDs;
    }

    public void setCredentials(ArrayList<Long> credentials) {
        this.credentialIDs = credentials;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

