package com.gpse.basis.web.controller;


import com.gpse.basis.domain.to_do_item.TodoItem;
import com.gpse.basis.domain.to_do_item.TodoItemService;
import com.gpse.basis.web.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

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
    @Secured("ADMIN")
    public List<TodoItem> showTodoItemList() {
        List<TodoItem> todoItems = service.getTodoList();
        return todoItems;
    }

    @GetMapping("/todos/{id:\\d+}")
    @Secured("ADMIN")
    public TodoItem showTodo(@PathVariable("id") final Long id) {
        if (service.getTodoById(id).isPresent()) {
            return service.getTodoById(id).get();
        } else {
            throw new BadRequestException();
        }
    }

    @DeleteMapping("/todos/delete/{id:\\d+}")
    @Secured("ADMIN")
    public void deleleTodo(@PathVariable("id") final Long id) {
        System.out.println("Deleting todo "+id);
        if (service.getTodoById(id).isPresent()) {
            service.deleteTodo(id);
        } else {
            throw new BadRequestException();
        }
    }

}
