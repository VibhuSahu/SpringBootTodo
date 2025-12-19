package com.polarbear.todo.routes;



import com.polarbear.todo.controller.TodoController;
import com.polarbear.todo.models.TodoModel;
import com.polarbear.todo.models.TodoUpdateModel;
import jakarta.validation.Valid;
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
        return controller.getAllTodos();
    }

    @GetMapping("/getDataWithId/{id}")
    public TodoModel GetDataWithID(@PathVariable int id) {
        return controller.getTodoById(id);
    }

    @PostMapping("/createData")
    public String CreateData(@Valid @RequestBody TodoModel Data) {
        return controller.addTodo(Data);
    }

    @PostMapping("/CreateDataInBulk")
    public String CreateDataInBulk(@Valid @RequestBody List<TodoModel> Data) {
        return controller.addTodosInBulk(Data);
    }

    @PutMapping("/UpdataData/{id}")
    public String UpdateData(@PathVariable int id ,@RequestBody TodoUpdateModel Data) {
        return controller.updateTodo(id, Data.getTitle(), Data.getDetails());
    }

    @DeleteMapping("/DeleteDataWithID/{id}")
    public String DeleteDataWithID(@PathVariable int id) {
        return controller.deleteTodo(id);
    }

}
