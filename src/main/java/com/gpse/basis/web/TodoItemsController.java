package com.gpse.basis.web;


import com.gpse.basis.domain.TodoItem.TodoItem;
import com.gpse.basis.domain.TodoItem.TodoItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class TodoItemsController {

    private TodoItemService service;

    @Autowired
    public TodoItemsController(TodoItemService service) {
        this.service = service;
    }

    @GetMapping("/todos")
    public List<TodoItem> showTodoItemList() {
        List<TodoItem> todoItems = service.getTodoList();
        return todoItems;
    }

    @GetMapping("/todos/{id:\\d+}")
    public TodoItem showTodo(@PathVariable("id") final Long id) {
        if (service.getTodoById(id).isPresent()) {
            return service.getTodoById(id).get();
        } else {
            throw new BadRequestException();
        }
    }

    @DeleteMapping("/todos/delete/{id:\\d+}")
    public void deleleTodo(@PathVariable("id") final Long id) {
        System.out.println("Deleting todo "+id);
        if (service.getTodoById(id).isPresent()) {
            service.deleteTodo(id);
        } else {
            throw new BadRequestException();
        }
    }

}
