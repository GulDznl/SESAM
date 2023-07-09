package com.gpse.basis.web;

import com.gpse.basis.domain.credentials.Credential;

import java.util.List;

public class CredentialRequest {

    private Credential credential;
    private List<CredentialAttributeRequest> attributes;

    public Credential getCredential() {
        return this.credential;
    }

    public void setCredential(Credential credential) {
        this.credential = credential;
    }

    public List<CredentialAttributeRequest> getAttributes() {
        return attributes;
    }

    public void setAttributes(List<CredentialAttributeRequest> attributes) {
        this.attributes = attributes;
    }
}

