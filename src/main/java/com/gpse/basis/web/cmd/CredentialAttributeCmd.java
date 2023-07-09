package com.gpse.basis.web.cmd;

/**
 * Klasse zum erstellen und editieren von Credential Attributen.
 * {@link com.gpse.basis.domain.credentials.CredentialAttribute}
 */
public class CredentialAttributeCmd {
    String name;
    String dataType;
    String credentialAttributeValue;

    private String clientRepresentation;

    public String getClientRepresentation() {
        return clientRepresentation;
    }

    public void setClientRepresentation(String clientRepresentation) {
        this.clientRepresentation = clientRepresentation;
    }

    public String getCredentialAttributeValue() {
        return credentialAttributeValue;
    }

    public void setCredentialAttributeValue(String credentialAttributeValue) {
        this.credentialAttributeValue = credentialAttributeValue;
    }

    public String getDataType() {
        return dataType;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

