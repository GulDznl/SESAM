package com.gpse.basis.domain.credentialMapping;

import com.gpse.basis.domain.credentials.Credential;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * CredentialMapping Klasse repräsentiert die Mappings.
 */
@Entity
public class CredentialMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int id;

    @Column
    private String name;

    /**
     * Die Credentials, die dieses Mapping trägt.
     */
    @ManyToMany
    List<Credential> credentials = new ArrayList<>();

    protected CredentialMapping() {
    }

    public CredentialMapping(String name) {
        this.name = name;
    }

    public int getId() {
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

    public List<Credential> getCredentials() {
        return credentials;
    }

    public void setCredentials(List<Credential> credentials) {
        this.credentials = credentials;
    }
}
