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


    public int getId() {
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

    @Column
    private String name;



    @OneToMany
    List<Credential> credentials = new ArrayList<>();

    protected CredentialMapping(){
    }

    public CredentialMapping(int id, String name){
        this.id = id;
        this.name = name;
    }

    public List<Credential> getCredentials() {
        return credentials;
    }

    public void addCredential(Credential credential) {
        credentials.add(credential);
    }
}
