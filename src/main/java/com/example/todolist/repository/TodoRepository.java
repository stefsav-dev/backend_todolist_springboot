package com.example.todolist.repository;

import com.example.todolist.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
    List<Todo> findByCompleted(boolean completed);
    List<Todo> findByPriorityOrderByDueDateAsc(Todo.Priority priority);
    List<Todo> findByOrderByDueDateAsc();
    List<Todo> findByTitleContainingIgnoreCase(String title);
}

