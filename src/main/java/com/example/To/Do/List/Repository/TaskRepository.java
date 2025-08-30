package com.example.To.Do.List.Repository;

import com.example.To.Do.List.Entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task,Long> {

}
