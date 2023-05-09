package com.gpse.basis.domain.Credentials;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.gpse.basis.domain.Users.Users;
import jakarta.persistence.*;
import com.gpse.basis.domain.CredentialScheme.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Credential {

    @OneToOne
    private CredentialScheme scheme;

    @Id
    @Column
    private Long id;

    @Column
    private String name;

    @ManyToMany
    @JoinTable(
            name = "CREDENTIAL_ISSUERS",
            joinColumns = @JoinColumn(name = "CRED_ID"),
            inverseJoinColumns = @JoinColumn(name = "USERNAME"))
    private List<Users> issuers = new ArrayList<>();

    @Lob
    @Column
    private String description;


    @ElementCollection

    private List<String> attribute= new ArrayList<>();

    @ElementCollection

    private List<String> knownAttribute = new ArrayList<>();

    @OneToMany

    List<CredentialAttribute> credentialAttributes = new ArrayList<>();

    protected Credential(){

    }

    public Credential(final Long id, final String name, final String description)
    {
        this.id = id;
        this.name = name;
        this.description = description;

    }

    public Credential(final Long id, final String name, final String description, ArrayList<String> attributes, ArrayList<String> knownAttributes)
    {
        this.id = id;
        this.name = name;
        this.description = description;

    }

    public Credential(CredentialScheme credentialScheme, Long valueOf, String name, List<CredentialAttribute> credentialAttributes) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    // add user object to issuers list //
    public void addIssuer(Users newIssuer)
    {
        this.issuers.add(newIssuer);
    }

    // remove issuer by username //
    public boolean removeIssuer(String username)
    {
        for(Users u: issuers)
        {
            if(u.getUsername().equals(username))
            {
                issuers.remove(username);
                return true;
            }
        }
        return false;
    }

    public CredentialScheme getScheme() {
        return scheme;
    }

    public void setScheme(CredentialScheme scheme) {
        this.scheme = scheme;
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

    public List<Users> getIssuers() {
        return issuers;
    }

    public void setIssuers(List<Users> issuers) {
        this.issuers = issuers;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getAttribute() {

        return attribute;

    }

    public void setAttribute(List<String> attribute) {

        this.attribute = attribute;

    }

    public List<String> getKnownAttribute() {

        return knownAttribute;

    }

    public void setKnownAttribute(List<String> knownAttribute) {

        this.knownAttribute = knownAttribute;

    }

    public List<CredentialAttribute> getCredentialAttributes() {

        return credentialAttributes;

    }

    public void setCredentialAttributes(List<CredentialAttribute> credentialAttributes) {

        this.credentialAttributes = credentialAttributes;

    }

}
