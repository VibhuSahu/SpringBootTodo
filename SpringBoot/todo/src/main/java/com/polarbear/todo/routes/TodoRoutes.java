package com.polarbear.todo.routes;


import com.polarbear.todo.controller.TodoController;
import com.polarbear.todo.models.TodoModel;
import com.polarbear.todo.models.TodoUpdateModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TodoRoutes {

    @Autowired
    private TodoController controller;

    @GetMapping("/")
    public String HelloWorld() {
        return "Hello World";
    }

    @GetMapping("/getAllData")
    public List<TodoModel> GetAllData() {
        return controller.GetAllTodo();
    }

    @GetMapping("/getDataWithId/{id}")
    public TodoModel GetDataWithID(@PathVariable int id) {
        return controller.GetTodoWithID(id);
    }

    @PostMapping("/createData")
    public String CreateData(@RequestBody TodoModel Data) {
        return controller.AddTODO(Data);
    }

    @PostMapping("/CreateDataInBulk")
    public String CreateDataInBulk(@RequestBody List<TodoModel> Data) {
        return controller.AddTodoInBulk(Data);
    }

    @PutMapping("/UpdataData/{id}")
    public String UpdateData(@PathVariable int id ,@RequestBody TodoUpdateModel Data) {
        return controller.ChangeTodoWithID(id, Data.getTitle(), Data.getDetails());
    }

    @DeleteMapping("/DeleteDataWithID/{id}")
    public String DeleteDataWithID(@PathVariable int id) {
        return controller.DeleteTodoData(id);
    }

}
