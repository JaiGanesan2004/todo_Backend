   package dev.io.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import dev.io.project.models.Todo;
import dev.io.project.repository.TodoRepository;
import lombok.extern.slf4j.Slf4j;

@Service
public class TodoService {
	@Autowired
	private TodoRepository todoRepo;
	
	public Todo createTodo(Todo todo) {
		return todoRepo.save(todo);
	}
	
	public Todo getTodoById(Long id) {
		return todoRepo.findById(id).orElseThrow(() -> new RuntimeException("Todo with given id not found"));
	}

	public List<Todo> getTodos() {
		return todoRepo.findAll();
	}
	
	public Todo updateTodo(Todo todo) {
		return todoRepo.save(todo);
	}
	
	public String deleteTodoById(Long id) {
		todoRepo.delete(getTodoById(id));	 
		return "todo with " + id + " is deleted!";
	}
	
	public void deleteTodo(Todo todo) {
		todoRepo.delete(todo);
	}
	
	public Page<Todo> getAllTodosPage(int page, int size){
		Pageable pageable = PageRequest.of(page, size);
		return todoRepo.findAll(pageable);
	}
	
}
