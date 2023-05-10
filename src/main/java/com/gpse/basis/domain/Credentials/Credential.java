package com.gpse.basis.domain.Credentials;

import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttribute;
import com.gpse.basis.domain.Users.Users;
import com.gpse.basis.domain.CredentialScheme.CredentialScheme;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Credential {

    @ManyToOne
    private CredentialScheme scheme;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long id;

    @Column
    private String name;

    @ManyToMany
    private List<Users> issuers = new ArrayList<>();

    @Lob
    @Column
    private String description;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "parent_id", referencedColumnName = "id")
    List<CredentialAttribute> attributes = new ArrayList<>();

    @OneToMany
    List<CredentialAttribute> credentialAttributes = new ArrayList<>();


    protected Credential(){

    }

    public Credential( final String name, final String description, ArrayList<CredentialAttribute> attribute){
        for(CredentialAttribute att:attributes){
            att.setCredential(this);
        }
        this.attributes = attribute;

        this.name = name;
        this.description = description;
    }

    public Credential(CredentialScheme scheme, Long id, String name, List<CredentialAttribute> credentialAttributes) {
        this.scheme = scheme;
        this.id = id;
        this.name = name;
        this.credentialAttributes = credentialAttributes;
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
        return credentialAttributes;
    }

    public void setCredentialAttributes(List<CredentialAttribute> credentialAttributes) {
        this.credentialAttributes = credentialAttributes;
    }


}
