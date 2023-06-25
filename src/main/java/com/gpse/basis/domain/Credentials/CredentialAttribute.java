package com.gpse.basis.domain.Credentials;

import jakarta.persistence.*;

/**
 * CredentialAttribute Klasse repräsentiert die Attribute eines Credentials.
 */
@Entity
@Table(name = "attributes_credential")
public class CredentialAttribute {

    @ManyToOne
    private Credential credential;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;

    @Column
    private String credentialAttributeValue;

    @Column
    private String clientRepresentation;

    @Column
    private String dataType;

    /**
     * Konstrukter für die CredentialAttributes.
     * @param name
     * @param credentialAttributeValue
     * @param dataType
     * @param clientRepresentation
     */
    public CredentialAttribute(String name, String credentialAttributeValue, String dataType,
                                 String clientRepresentation) {
        this.name = name;
        this.credentialAttributeValue = credentialAttributeValue;
        this.dataType = dataType;
        this.clientRepresentation = clientRepresentation;
    }

    public CredentialAttribute() {

    }

    public Credential getCredential() {
        return credential;
    }

    public void setCredential(Credential credential) {
        this.credential = credential;
    }

    public String getCredentialAttributeValue() {
        return credentialAttributeValue;
    }

    public void setCredentialAttributeValue(String credentialAttributeValue) {
        this.credentialAttributeValue = credentialAttributeValue;
    }

    public String getClientRepresentation() {
        return clientRepresentation;
    }

    public void setClientRepresentation(String clientRepresentation) {
        this.clientRepresentation = clientRepresentation;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDataType() {
        return dataType;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }
}
