package Springprjt.demo.service;

import Springprjt.demo.models.Todo;
import Springprjt.demo.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {


private TodoRepository todoRepository;

public TodoService(TodoRepository todoRepository){
    this.todoRepository = todoRepository;
}


public Todo createTodo(@org.springframework.lang.NonNull Todo todo){
  return todoRepository.save(todo);
}
//to get the row by id
@SuppressWarnings("null")
public Todo getTodoById(Long id){
    return todoRepository.findById(id).orElseThrow(()-> new RuntimeException("Todo NotFound"));
}
//to gett all the list of rows from the database
public List<Todo> GetAllTodo(){
    return todoRepository.findAll();
}
public Todo updateTodo(@org.springframework.lang.NonNull Todo todo){
    return todoRepository.save(todo);
}
@SuppressWarnings("null")
public void deleteTodoId(Long id){
    Todo todo = getTodoById(id);
    todoRepository.delete(todo);
    
}
public void deleteTodo(@org.springframework.lang.NonNull Todo todo){
    todoRepository.delete(todo);
}
@SuppressWarnings("null")
public Todo markCompleted(Long id) {
    Todo todo = todoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Not found"));

    todo.setCompleted(true);
    return todoRepository.save(todo);
}


}
