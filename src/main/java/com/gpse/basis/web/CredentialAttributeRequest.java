package com.gpse.basis.web;

import com.gpse.basis.domain.credentials.CredentialAttribute;

public class CredentialAttributeRequest {

    private CredentialAttribute attribute;
    private Object value;

    public CredentialAttribute getAttribute() {
        return attribute;
    }

    public void setAttribute(CredentialAttribute attribute) {
        this.attribute = attribute;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }
}
