package com.gpse.basis.web.cmd;

import com.gpse.basis.domain.credential_scheme.CredentialScheme;

import java.util.ArrayList;
import java.util.List;

/**
 * Klasse zum erstellen und editieren von Credentials. {@link com.gpse.basis.domain.credentials.Credential}
 */
public class CredentialCmd {

    private ArrayList<CredentialAttributeCmd> attributes;

    private CredentialScheme scheme;
    private String name;

    private String description;


    private List<String> requirements;

    public List<String> getRequirements() {
        return requirements;
    }

    public void setRequirements(List<String> requirements) {
        this.requirements = requirements;
    }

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public CredentialScheme getScheme() {
        return scheme;
    }

    public void setScheme(CredentialScheme scheme) {
        this.scheme = scheme;
    }


}

