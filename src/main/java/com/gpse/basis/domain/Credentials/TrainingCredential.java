package com.gpse.basis.domain.Credentials;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class TrainingCredential {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private CredentialDefinition credentialDefinition;

    @ManyToOne
    private TrainingCredentialType trainingCredentialType;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false)
    private LocalDate expirationDate;

    public TrainingCredential() {
    }

    public TrainingCredential(CredentialDefinition credentialDefinition, TrainingCredentialType trainingCredentialType, String firstName, String lastName, LocalDate expirationDate) {
        this.credentialDefinition = credentialDefinition;
        this.trainingCredentialType = trainingCredentialType;
        this.firstName = firstName;
        this.lastName = lastName;
        this.expirationDate = expirationDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CredentialDefinition getCredentialDefinition() {
        return credentialDefinition;
    }

    public void setCredentialDefinition(CredentialDefinition credentialDefinition) {
        this.credentialDefinition = credentialDefinition;
    }

    public TrainingCredentialType getTrainingCredentialType() {
        return trainingCredentialType;
    }

    public void setTrainingCredentialType(TrainingCredentialType trainingCredentialType) {
        this.trainingCredentialType = trainingCredentialType;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }
}
