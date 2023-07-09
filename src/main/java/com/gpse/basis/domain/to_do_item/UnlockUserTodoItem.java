package com.gpse.basis.domain.to_do_item;

import jakarta.persistence.*;

@Entity
@PrimaryKeyJoinColumn(name = "super_id", referencedColumnName = "id")
public class UnlockUserTodoItem extends TodoItem {

    @Column
    private String username;
    public UnlockUserTodoItem() {

    }

    public UnlockUserTodoItem(Long id, String username) {

        super(id,"UnlockUser");
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
