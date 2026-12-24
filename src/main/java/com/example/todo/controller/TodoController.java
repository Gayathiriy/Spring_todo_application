package com.example.todo.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;

import java.util.List;

import org.springframework.http.HttpStatus;
import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;

import com.example.todo.service.TodoService;

import jakarta.validation.Valid;
@RestController //post,put,delete,get
@RequestMapping("/api/todo")

public class TodoController {
    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }
    @PostMapping("/posttodo")
    public ResponseEntity<TodoModel> postTodo(@Valid@RequestBody TodoRequest request) {
        TodoModel todo = todoService.postTodo(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(todo);
    }

    @GetMapping("getalltodo")
    public ResponseEntity<List<TodoModel>> getAllTodos() {
        return ResponseEntity.ok(todoService.getAllTodos());
    }

    @GetMapping("gettodobyid/{id}")
    public ResponseEntity<TodoModel> getTodoById(@PathVariable Long id) {
        return ResponseEntity.ok(todoService.getTodoById(id));
    }


    @PutMapping("updatetodobyid/{id}")
    public ResponseEntity<TodoModel> updateTodoById(@PathVariable Long id,@RequestBody TodoRequest request) {
        return ResponseEntity.ok(todoService.updateTodoById(id, request));
    }

    @DeleteMapping("deletetodobyid/{id}")
    public ResponseEntity<Void> deleteTodoById(@PathVariable Long id) {
        todoService.deleteTodoById(id);
        return ResponseEntity.noContent().build();
    }
}
