package com.gpse.basis.web.cmd;

import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttribute;
import com.gpse.basis.domain.Credentials.CredentialAttribute;

import java.util.ArrayList;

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
