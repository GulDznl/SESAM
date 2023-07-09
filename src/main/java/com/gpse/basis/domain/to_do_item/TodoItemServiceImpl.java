package com.gpse.basis.domain.to_do_item;

import com.gpse.basis.domain.credentials.*;
import com.gpse.basis.domain.users.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TodoItemServiceImpl implements TodoItemService {

    private final TodoItemRepository todoItemRepository;
    private final TodoListUtils todoListUtils;

    @Autowired
    public TodoItemServiceImpl(final TodoItemRepository todoItemRepository, TodoListUtils todoListUtils)
    {
        this.todoItemRepository = todoItemRepository;
        this.todoListUtils =todoListUtils;
    }

    @Override
    public List<TodoItem> getTodoList()
    {
        todoItemRepository.deleteAll();
        final List<TodoItem> todoList = new ArrayList<>();
        Long todoId = (long) 0;

        // unlock user items
        for(String username: todoListUtils.getLockedUsernames())
        {
            this.createNewUnlockUserTodo(todoId,username);
        }

        // issuer request items
        for(Users user: todoListUtils.getUsersWithCredentialRequests()) {
            for(Credential requestedCredential: user.getRequestedCredentials()) {
                this.createNewIssuerRequestTodo(todoId,user.getUsername(),requestedCredential.getId());
            }
        }


        todoItemRepository.findAll().forEach(todoList::add);

        return todoList;
    }

    @Override
    public Optional<TodoItem> getTodoById(Long id)
    {
        return todoItemRepository.findById(id);
    }



    @Override
    public UnlockUserTodoItem createNewUnlockUserTodo( Long id, String username )
    {
        final UnlockUserTodoItem newTodo = new UnlockUserTodoItem( id,username );

        final UnlockUserTodoItem saved = todoItemRepository.save(newTodo);
        return saved;
    }

    @Override
    public IssuerRequestTodoItem createNewIssuerRequestTodo(Long id, String username, Long credentialId) {
        final IssuerRequestTodoItem newTodo = new IssuerRequestTodoItem( id,username,credentialId );

        final IssuerRequestTodoItem saved = todoItemRepository.save(newTodo);
        return saved;
    }


    @Override
    public void deleteTodo(Long id) {
        todoItemRepository.deleteById(id);
    }


}
