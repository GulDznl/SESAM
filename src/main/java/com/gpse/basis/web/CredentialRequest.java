package com.gpse.basis.web;

import com.gpse.basis.domain.CredentialScheme.CredentialScheme;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttribute;
import org.springframework.data.util.Pair;

import java.util.List;

public class CredentialRequest {

    private CredentialScheme credentialScheme;
    private List<CredentialAttributeRequest> attributes;

    public CredentialScheme getCredentialScheme() {
        return credentialScheme;
    }

    public void setCredentialScheme(CredentialScheme credentialScheme) {
        this.credentialScheme = credentialScheme;
    }

    public List<CredentialAttributeRequest> getAttributes() {
        return attributes;
    }

    public void setAttributes(List<CredentialAttributeRequest> attributes) {
        this.attributes = attributes;
    }

    /**
    private CredentialScheme credentialScheme;
    private List<Pair<CredentialSchemeAttribute, Object>> attributes;

    public CredentialScheme getCredentialScheme() {
        return credentialScheme;
    }

    public void setCredentialScheme(CredentialScheme credentialScheme) {
        this.credentialScheme = credentialScheme;
    }

    public List<Pair<CredentialSchemeAttribute, Object>> getAttributes() {
        return attributes;
    }

    public void setAttributes(List<Pair<CredentialSchemeAttribute, Object>> attributes) {
        this.attributes = attributes;
    } **/
}

