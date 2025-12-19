package dev.io.project.controller;

import java.util.List;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import dev.io.project.models.Todo;
import dev.io.project.service.TodoService;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/todo")
@Slf4j
public class TodoController {
	@Autowired
	private TodoService todoServ;

	@ApiResponses( value = { //for single controller method
			@ApiResponse(responseCode = "200" , description = "Successfully Retrieved the list of Todos"),
			@ApiResponse(responseCode = "404" , description = "Lol not Found!")
	})
	@GetMapping
	ResponseEntity<List<Todo>> getTodos(){
		return new ResponseEntity<>(todoServ.getTodos(),HttpStatus.OK);
	}
	
	@GetMapping("/page")
	ResponseEntity<Page<Todo>> getTodosPage(@RequestParam int page, @RequestParam int size){
		return new ResponseEntity<>(todoServ.getAllTodosPage(page,size),HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	ResponseEntity<Todo> getTodoById(@PathVariable Long id) {
		try {
		Todo foundTodo = todoServ.getTodoById(id);
		return new ResponseEntity<>(foundTodo,HttpStatus.OK);
		}
		catch(RuntimeException e) {
			return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
		}
	}
	
	//
	@PostMapping("/create")
	ResponseEntity<Todo> createTodo(@RequestBody Todo body) {
		return new ResponseEntity<>(todoServ.createTodo(body),HttpStatus.CREATED);
	}
	
	@PutMapping("/update")
	ResponseEntity<Todo> todoUpdate(@RequestBody Todo data) {
		return new ResponseEntity<>(todoServ.updateTodo(data),HttpStatus.ACCEPTED);
	}
	
	@DeleteMapping("/delete/{id}")
	ResponseEntity<String> deleteTodoById(@PathVariable Long id) {
		return new ResponseEntity<>(todoServ.deleteTodoById(id),HttpStatus.OK);
	}
}
