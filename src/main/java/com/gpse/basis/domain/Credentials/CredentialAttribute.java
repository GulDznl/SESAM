package com.gpse.basis.domain.Credentials;

import jakarta.persistence.*;

@Entity
@Table(name = "attributes_credential")
public class CredentialAttribute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;

    @Column
    private String credentialAttributeValue;

    @Column
    private String dataType;
    public  CredentialAttribute (String name, String credentialAttributeValue, String dataType) {
        this.name = name;
        this.credentialAttributeValue = credentialAttributeValue;
        this.dataType = dataType;
    }

    public CredentialAttribute () {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Object getValue() {
        return credentialAttributeValue;
    }

    public void setValue(String credentialAttributeValue) {
        this.credentialAttributeValue = credentialAttributeValue;
    }

    public String getDataType() {
        return dataType;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }
}
