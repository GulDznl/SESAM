package com.gpse.basis.domain.CredentialMapping;

import com.gpse.basis.domain.Credentials.Credential;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
public class CredentialMapping {

    @Id
    @Column
    private int id;


    @Column
    private String name;
    @OneToMany
    List<Credential> credentials = new ArrayList<>();

    protected CredentialMapping(){
    }

    public CredentialMapping(int id, String name, List<Credential> credentials){
        this.id = id;
        this.name = name;
        this.credentials = credentials;
    }
}
