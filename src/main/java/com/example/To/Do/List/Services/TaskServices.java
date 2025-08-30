package com.example.To.Do.List.Services;

import com.example.To.Do.List.Entity.Task;
import com.example.To.Do.List.Repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServices {

    @Autowired
    private TaskRepository taskRepository;

    public List<Task> getAll(){
        List<Task> all = taskRepository.findAll();
        return all;
    }

    public String postTask(String title) {
        Task task = new Task();
        task.setTittle(title);
        task.setCompleted(false);
        taskRepository.save(task);
        return "Task Submited";
    }

    public void deletTask(Long id) {
        taskRepository.deleteById(id);
    }

    public void toggelTask(Long id) {
        Task task=taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(" Invalid id provided"));
        task.setCompleted(!task.isCompleted());
        taskRepository.save(task);
    }
}
