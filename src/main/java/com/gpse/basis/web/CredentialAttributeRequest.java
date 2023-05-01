package com.gpse.basis.web;

import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttribute;

public class CredentialAttributeRequest {

    private CredentialSchemeAttribute attribute;
    private Object value;

    public CredentialSchemeAttribute getAttribute() {
        return attribute;
    }

    public void setAttribute(CredentialSchemeAttribute attribute) {
        this.attribute = attribute;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }
}
