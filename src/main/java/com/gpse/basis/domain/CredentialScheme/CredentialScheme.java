package com.gpse.basis.domain.CredentialScheme;

import com.gpse.basis.domain.Credentials.Credential;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * CredentialScheme Klasse repräsentiert ein Credential Schema in der Anwendung.
 */
@Entity
public class CredentialScheme {
    @Id
    @Column
    private int id;

    /**
     * Die Credentials, die dem Schema angehören.
     */
    @OneToMany(fetch = FetchType.EAGER)
    List<Credential> credentials = new ArrayList<>();

    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> attributes = new ArrayList<>();

    @Column
    private String name;

    /**
     * Liste der Attribute des Credential Schemas.
     */
    @OneToMany(fetch = FetchType.EAGER)
    List<CredentialSchemeAttribute> credentialSchemeAttributes = new ArrayList<>();

    protected CredentialScheme() {

    }

    /**
     * Konstrukter, wenn ein neues CredentialScheme erstellt wird.
     * @param id
     * @param name
     * @param attributes
     */
    public CredentialScheme(int id, String name, List<String> attributes) {
        this.id = id;
        this.name = name;
        this.attributes = attributes;
    }

    /**
     * Konstrukter, wenn ein neues CredentialScheme erstellt wird.
     * @param id
     * @param name
     * @param attributes
     * @param credentialSchemeAttributes
     */
    public CredentialScheme(int id, String name, List<String> attributes,
                            List<CredentialSchemeAttribute> credentialSchemeAttributes) {
        this.id = id;
        this.name = name;
        this.attributes = attributes;
        this.credentialSchemeAttributes = credentialSchemeAttributes;
    }


    public List<String> getAttributes() {
        return attributes;
    }

    public void setAttributes(List<String> attributes) {
        this.attributes = attributes;
    }
    public List<Credential> getCredentials() {
        return credentials;
    }

    public void setCredentials(List<Credential> credentials) {
        this.credentials = credentials;
    }

    public long getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<CredentialSchemeAttribute> getCredentialSchemeAttributes() {
        return credentialSchemeAttributes;
    }

    public void setCredentialSchemeAttributes(List<CredentialSchemeAttribute> credentialSchemeAttributes) {
        this.credentialSchemeAttributes = credentialSchemeAttributes;
    }
}
