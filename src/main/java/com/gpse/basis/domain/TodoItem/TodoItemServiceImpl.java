package com.gpse.basis.domain.TodoItem;

import com.gpse.basis.domain.Credentials.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TodoItemServiceImpl implements TodoItemService {

    private final TodoItemRepository todoItemRepository;

    @Autowired
    public TodoItemServiceImpl(final TodoItemRepository todoItemRepository)
    {
        this.todoItemRepository = todoItemRepository;
    }

    @Override
    public List<TodoItem> getTodoList()
    {
        final List<TodoItem> todoList = new ArrayList<>();

        todoItemRepository.findAll().forEach(todoList::add);

        return todoList;
    }

    @Override
    public Optional<TodoItem> getTodoById(Long id)
    {
        return todoItemRepository.findById(id);
    }

    @Override
    public TodoItem createNewTodo( Long id)
    {
        final TodoItem newTodo = new TodoItem( id );

        final TodoItem saved = todoItemRepository.save(newTodo);
        return saved;

    }
}
