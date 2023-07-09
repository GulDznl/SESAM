package com.gpse.basis.domain.to_do_item;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;

@Entity
@PrimaryKeyJoinColumn(name = "super_id", referencedColumnName = "id")
public class IssuerRequestTodoItem extends TodoItem {

    // issuer username
    @Column
    private String username;


    // ID of requested credential
    @Column
    private Long credentialId;

    public IssuerRequestTodoItem() {

    }

    public IssuerRequestTodoItem(Long id, String username, Long credentialId) {

        super(id,"IssuerRequest");
        this.username = username;
        this.credentialId = credentialId;
    }

    public String getUsername() {
        return username;
    }

    public Long getCredentialId() { return credentialId;}
}
