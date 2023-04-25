package com.gpse.basis.domain.Credentials;

import jakarta.persistence.*;

@NamedQuery(
        name = "Credential.findByCredentialDefinitionId",
        query = "SELECT c FROM CredentialDefinition c WHERE credentialDefinitionId = :credentialDefinitionId"
)

@Entity
public class CredentialDefinition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String credentialDefinitionId;

    public CredentialDefinition(String credentialDefinitionId){
        this.credentialDefinitionId = credentialDefinitionId;
    }

    protected CredentialDefinition() {

    }

    public String getCredentialDefinitionId() {
        return credentialDefinitionId;
    }

    public void setCredentialDefinitionId(String credentialDefinitionId) {
        this.credentialDefinitionId = credentialDefinitionId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

}
