package com.example.To.Do.List.Controller;

import com.example.To.Do.List.Entity.Task;
import com.example.To.Do.List.Services.TaskServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller

public class TaskController {

    @Autowired
    private TaskServices taskServices;

    @GetMapping
    public String getTasks(Model model){
        List<Task> tasks = taskServices.getAll();
        model.addAttribute("task",tasks);
        return "task";
        // ye tasks me store kardega database se cheeze fetch karke aur fir task nam ke html page ko dhundega usme bhej dega use
    }
    @PostMapping
    public String postTask(@RequestParam String title){
        taskServices.postTask(title);
        return "redirect:/";
        // ye tasks me store kardega database se cheeze fetch karke aur fir task nam ke html page ko dhundega usme bhej dega use
    }

    @GetMapping("/{id}/delet")
    public String deletTask(@PathVariable Long id){
        taskServices.deletTask(id);
        return "redirect:/";
    }
    @GetMapping("/{id}/toggel")
    public String toggelTask(@PathVariable Long id){
        taskServices.toggelTask(id);
        return "redirect:/";
    }
}
