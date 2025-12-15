package com.polarbear.todo.controller;


import com.polarbear.todo.models.TodoModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Service
public class TodoController {
    // CRUD
    private List<TodoModel> TodoList = new ArrayList<>();

    public TodoController() {
        TodoList.add(new TodoModel(1, "Buy Groceries", "Purchase milk, bread, and eggs"));
        TodoList.add(new TodoModel(2, "Workout", "Go for a 30-minute run"));
        TodoList.add(new TodoModel(3, "Study Java", "Practice Spring Boot basics"));
        TodoList.add(new TodoModel(4, "Meeting", "Team sync at 10 AM"));
        TodoList.add(new TodoModel(5, "Read Book", "Read 20 pages before sleep"));
    }

    public List<TodoModel> GetAllTodo() {
        return TodoList;
    }

    public TodoModel GetTodoWithID(int id) {
        for (TodoModel todo: TodoList) {
            if (todo.getId() == id) {
                return todo;
            }
        }
        return null;
    }

    public String AddTODO (TodoModel Data) {
        TodoList.add(Data);
        return "Data Add Succesfully";
    }

    public String AddTodoInBulk(List<TodoModel> Data) {
        TodoList.addAll(Data);
        return "All Data Succesfully";
    }

    public String ChangeTodoWithID(int id, String Title, String Detail) {
        for (TodoModel todo: TodoList) {
            if (todo.getId() == id) {
                todo.setData(Title, Detail);

                return "Data Change Succesfully";
            }
        }
        return "Data not found";
    }

    public String DeleteTodoData(int id) {
        for (TodoModel todo: TodoList) {
            if (todo.getId() == id) {
                TodoList.remove(todo);
                return "Data is Deleted Successfully";
            }
        }
        return "Data not found";
    }
}
