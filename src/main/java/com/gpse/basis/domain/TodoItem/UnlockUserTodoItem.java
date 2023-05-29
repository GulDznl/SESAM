package com.gpse.basis.domain.TodoItem;

import jakarta.persistence.*;

@Entity
@PrimaryKeyJoinColumn(name = "super_id", referencedColumnName = "id")
public class UnlockUserTodoItem extends TodoItem {

    @Column
    private String username;
    public UnlockUserTodoItem() {

    }

    public UnlockUserTodoItem(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
