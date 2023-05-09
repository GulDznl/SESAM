package com.gpse.basis.web.cmd;

import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttribute;
import com.gpse.basis.domain.Credentials.CredentialAttribute;

import java.util.ArrayList;

public class CredentialCmd {

    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    private ArrayList<CredentialAttribute> attributes;
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<CredentialAttribute> getAttributes() {
        return attributes;
    }

    public void setAttributes(ArrayList<CredentialAttribute> attributes) {
        this.attributes = attributes;
    }

}
