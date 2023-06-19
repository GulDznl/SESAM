package com.gpse.basis.web.cmd;

import java.util.ArrayList;

/**
 * Klasse zum erstellen und editieren von Credentials. {@link com.gpse.basis.domain.Credentials.Credential}
 */
public class CredentialCmd {

    private ArrayList<CredentialAttributeCmd> attributes;
    private String name;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<CredentialAttributeCmd> getAttributes() {
        return attributes;
    }

    public void setAttributes(ArrayList<CredentialAttributeCmd> attributes) {
        this.attributes = attributes;
    }

}

