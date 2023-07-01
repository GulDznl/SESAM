package com.gpse.basis.domain.TodoItem;

public class TodoListUtils {

    // generates to-do items
    public static void updateTodoList(TodoItemService todoService) {
        long todoId = 1;


        todoService.createNewUnlockUserTodo(todoId ,"user3");
    }
}
