package com.gpse.basis.domain.Credentials;

import jakarta.persistence.*;

@NamedQuery(
        name = "TrainingCredentialType.findByTypOfTraining",
        query = "SELECT c FROM TrainingCredentialType c WHERE typeOfTraining = :typeOfTraining"
)
@Entity
public class TrainingCredentialType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String typeOfTraining;

    public TrainingCredentialType() {
    }

    public TrainingCredentialType(String typeOfTraining) {
        this.typeOfTraining = typeOfTraining;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTypeOfTraining() {
        return typeOfTraining;
    }

    public void setTypeOfTraining(String typeOfTraining) {
        this.typeOfTraining = typeOfTraining;
    }
}
