package com.gpse.basis.domain.credentials;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.gpse.basis.domain.credential_mapping.CredentialMapping;
import com.gpse.basis.domain.users.Users;
import jakarta.persistence.*;
import com.gpse.basis.domain.credential_scheme.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Credential Klasse repräsentiert ein Credential in der Anwendung.
 */
@Entity
public class Credential {

    @ManyToOne
    private CredentialScheme scheme;

    @ManyToMany
    private List<CredentialMapping> mappings;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long id;

    @Column
    private String name;

    @JsonIgnore
    @ManyToMany
    @JoinTable(
            name = "CREDENTIAL_ISSUERS",
            joinColumns = @JoinColumn(name = "CRED_ID"),
            inverseJoinColumns = @JoinColumn(name = "USERNAME"))
    private List<Users> issuers = new ArrayList<>();

    @Lob
    @Column
    private String description;


    @Column
    private boolean intern;

    /**
     * Credentialattribute.
     */
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "parent_id", referencedColumnName = "id")
    List<CredentialAttribute> attributes = new ArrayList<>();

    /**
     * Credentialattribute.
     */
    @OneToMany(fetch = FetchType.EAGER)
    List<CredentialAttribute> credentialAttributes = new ArrayList<>();

    @ElementCollection(fetch = FetchType.EAGER)
    List<String> requirements = new ArrayList<>();

    protected Credential() {

    }

    /**
     * Konstrukter für ein Credential.
     *
     * @param name
     * @param description
     * @param attribute
     */
    public Credential(final String name, final String description, ArrayList<CredentialAttribute> attribute, CredentialScheme scheme, List<String> requirements,  boolean intern) {
        this.credentialAttributes = attribute;
        this.scheme = scheme;
        this.requirements = requirements;
        this.intern = intern;
        this.name = name;
        this.description = description;

    }

    // add user object to issuers list //
    public void addIssuer(Users newIssuer) {
        this.issuers.add(newIssuer);
    }

    /**
     * Entfernt den Herausgeber mit dem angegebenen Usernamen.
     *
     * @param username
     * @return Wahrheitswert, ob der gesuchte Herausgeber existiert
     */
    public boolean removeIssuer(String username) {
        for (Users u : issuers) {
            if (u.getUsername().equals(username)) {
                issuers.remove(username);
                return true;
            }
        }
        return false;
    }

    public boolean isIntern() {
        return intern;
    }

    public void setIntern(boolean intern) {
        this.intern = intern;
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

    public List<CredentialAttribute> getCredentialAttributes() {
        return this.credentialAttributes;

    }

    public void setCredentialAttributes(List<CredentialAttribute> credentialAttributes) {
        this.credentialAttributes = credentialAttributes;
    }

    public List<String> getRequirements() {
        return requirements;
    }

    public void setRequirements(List<String> requirements) {
        this.requirements = requirements;
    }

    public void addRequirement(String requirement) {
        this.requirements.add(requirement);
    }

    public void removeRequirement(String requirement) {
        this.requirements.remove(requirement);
    }
}
