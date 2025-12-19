package dev.io.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.io.project.models.Todo;


public interface TodoRepository extends JpaRepository<Todo,Long>{
	
}
