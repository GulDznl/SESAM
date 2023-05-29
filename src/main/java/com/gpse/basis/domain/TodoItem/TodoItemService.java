package com.gpse.basis.domain.TodoItem;

import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialAttribute;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface TodoItemService {

    // Returns a list of all credentials in the database //
    List<Credential> getTodoList();

    // Returns a single credential by its id //
    Optional<Credential> getTodoById(Long id);

    // Inserts a new credential definition into the database //
    Credential createNewTodo( Long id);

}