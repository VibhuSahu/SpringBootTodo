package com.polarbear.todo.Repos;

import com.polarbear.todo.models.TodoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoRepo extends JpaRepository<TodoModel, Integer> {
}
