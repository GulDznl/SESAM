package com.gpse.basis.web.cmd;

import java.util.ArrayList;

public class CredentialCmd {

    private ArrayList<String> knownAttributes;
    private ArrayList<String> attributes;
    private String name;

    private String description;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<String> getAttributes() {
        return attributes;
    }

    public void setAttributes(ArrayList<String> attributes) {
        this.attributes = attributes;
    }

    public ArrayList<String> getKnownAttributes() {
        return knownAttributes;
    }

    public void setKnownAttributes(ArrayList<String> knownAttributes) {
        this.knownAttributes = knownAttributes;
    }
}
