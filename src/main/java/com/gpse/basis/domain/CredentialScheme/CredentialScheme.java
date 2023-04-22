package com.gpse.basis.domain.CredentialScheme;

import com.gpse.basis.domain.Credentials.Credential;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
public class CredentialScheme {
    @Id
    @Column
    private int id;

    @OneToMany
    List<Credential> credentials = new ArrayList<>();
}
