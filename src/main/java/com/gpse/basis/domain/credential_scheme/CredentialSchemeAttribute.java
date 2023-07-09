package com.gpse.basis.domain.credential_scheme;

import jakarta.persistence.*;

/**
 * CredentialSchemeAttribute Klasse repräsentiert die Atrribute eines Credential Schemas.
 */
@Entity
public class CredentialSchemeAttribute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;

    @Column
    private String dataType;

    @Column
    private String clientRepresentation;

    /**
     * Konstrukter für CredentialSchemeAttribute.
     * @param name
     * @param dataType
     * @param clientRepresentation
     */
    public CredentialSchemeAttribute(String name, String dataType, String clientRepresentation) {
        this.name = name;
        this.dataType = dataType;
        this.clientRepresentation = clientRepresentation;
    }

    public CredentialSchemeAttribute() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getClientRepresentation() {
        return clientRepresentation;
    }

    public void setClientRepresentation(String clientRepresentation) {
        this.clientRepresentation = clientRepresentation;
    }
}
