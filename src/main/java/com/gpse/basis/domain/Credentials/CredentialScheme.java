package com.gpse.basis.domain.Credentials;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class CredentialScheme {
    @Id
    @Column
    private int id;


}
