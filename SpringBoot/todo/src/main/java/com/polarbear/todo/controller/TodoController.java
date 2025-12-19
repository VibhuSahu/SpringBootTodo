package com.polarbear.todo.controller;

import com.polarbear.todo.Repos.TodoRepo;
import com.polarbear.todo.models.TodoModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoController {

    @Autowired
    private TodoRepo todoRepo;

    public TodoController(TodoRepo todoRepo) {
        this.todoRepo = todoRepo;
    }

    public List<TodoModel> getAllTodos() {
        return todoRepo.findAll();
    }

    public TodoModel getTodoById(int id) {
        return todoRepo.findById(id).orElse(null);
    }

    public String addTodo(TodoModel todo) {
        todoRepo.save(todo);
        return "Todo added successfully";
    }

    public String addTodosInBulk(List<TodoModel> todos) {
        todoRepo.saveAll(todos);
        return "All todos added successfully";
    }

    public String updateTodo(int id, String title, String details) {
        TodoModel todo = todoRepo.findById(id).orElse(null);

        if (todo == null) {
            return "Todo not found";
        }

        todo.setTitle(title);
        todo.setDetails(details);
        todoRepo.save(todo);

        return "Todo updated successfully";
    }

    public String deleteTodo(int id) {
        if (!todoRepo.existsById(id)) {
            return "Todo not found";
        }
        todoRepo.deleteById(id);
        return "Todo deleted successfully";
    }
}
