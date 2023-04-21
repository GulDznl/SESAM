package com.gpse.basis.domain.SchemaDefinition;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class SchemaDefinition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private long id;

    @Column
    private String name;

    @ElementCollection
    private List<String> attribute= new ArrayList<>();;


    @ElementCollection
    private List<String> knownAttribute = new ArrayList<>();

    protected SchemaDefinition(){}
    public SchemaDefinition(String name, ArrayList<String> attribute,ArrayList<String> knownAttribute){
        this.name = name;
        this.attribute = attribute;
        this.knownAttribute = knownAttribute;
    }


    public List<String> getKnownAttribute() {
        return knownAttribute;
    }

    public void setKnownAttribute(List<String> knownAttribute) {
        this.knownAttribute = knownAttribute;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public List<String> getAttribute() {
        return attribute;
    }

    public void setAttribute(List<String> attribute) {
        this.attribute = attribute;
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
