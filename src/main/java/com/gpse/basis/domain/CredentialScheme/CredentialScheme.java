package com.gpse.basis.domain.CredentialScheme;

import com.gpse.basis.domain.Credentials.Credential;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class CredentialScheme {
    @Id
    @Column
    private int id;

    @OneToMany
    List<Credential> credentials = new ArrayList<>();

    @ElementCollection
    private List<String> attributes= new ArrayList<>();

    @Column
    private String name;

    @OneToMany
    List<CredentialSchemeAttribute> credentialSchemeAttributes = new ArrayList<>();

    protected CredentialScheme(){

    }
    public CredentialScheme(int id,String name, List<String> attributes){
        this.id = id;
        this.name = name;
        this.attributes = attributes;
    }

    public CredentialScheme(int id,String name, List<String> attributes,
                            List<CredentialSchemeAttribute> credentialSchemeAttributes){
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
