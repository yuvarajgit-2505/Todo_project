package Springprjt.demo.controller;

import Springprjt.demo.service.TodoService;
import Springprjt.demo.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/todo")

public class TodoController {
    @Autowired
    private TodoService todoService;

    //to get the row from the database with the id
    @SuppressWarnings("null")
    @GetMapping("/{id}")
    ResponseEntity<Todo> get(@PathVariable long id){
        try {
            Todo todo=todoService.getTodoById(id);
            return new ResponseEntity<>(todo,HttpStatus.OK);
        } catch (RuntimeException exception) {
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }

    }
    @SuppressWarnings("null")
    @PostMapping("/create")
    ResponseEntity<Todo> createuser(@RequestBody Todo todo){
       return new ResponseEntity<>(todoService.createTodo(todo), HttpStatus.CREATED) ;
        }
       
    @SuppressWarnings("null")
    @PutMapping
    ResponseEntity<Todo> updateuser(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.updateTodo(todo),HttpStatus.OK);
    }
   
    @DeleteMapping ("/{id}")
    void deleteuser(@PathVariable long id){
      todoService.deleteTodoId(id);
    }
    
    @GetMapping
    ResponseEntity<List<Todo>>  GetAllTodos(){
        return new ResponseEntity<List<Todo>>(todoService.GetAllTodo(),HttpStatus.OK);
    }
    @PutMapping("/complete/{id}")
public ResponseEntity<Todo> completeTodo(@PathVariable Long id) {
    return new ResponseEntity<>(todoService.markCompleted(id), HttpStatus.OK);
}

   

}
