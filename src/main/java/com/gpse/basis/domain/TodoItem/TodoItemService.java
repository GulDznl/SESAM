package com.gpse.basis.domain.TodoItem;

import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialAttribute;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface TodoItemService {

    // Returns a list of all todos in the database //
    List<TodoItem> getTodoList();

    // Returns a single to do by its id //
    Optional<TodoItem> getTodoById(Long id);


    // Deletes a to do //
    void deleteTodo(Long id);

    // Inserts a new to do  into the database //
    UnlockUserTodoItem createNewUnlockUserTodo( Long id, String username);

    IssuerRequestTodoItem createNewIssuerRequestTodo(Long id, String username, Long credentialId);

}