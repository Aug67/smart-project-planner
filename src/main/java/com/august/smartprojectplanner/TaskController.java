package com.august.smartprojectplanner;

import java.util.*;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;


@Controller
public class TaskController {

    private final TaskService taskSvc;
    private final SubtaskService subtaskSvc;

    public TaskController(TaskService taskSvc, SubtaskService subtaskSvc){
        this.taskSvc = taskSvc;
        this.subtaskSvc = subtaskSvc;
    }


    @GetMapping("/projects/{projectId}/subprojects/{subprojectId}")
    public String showTasks(@PathVariable int projectId,
                            @PathVariable int subprojectId,
                            Model model){
        List<Task> tasks = taskSvc.getTasksBySubprojectId(subprojectId);

        Map<Integer, List<Subtask>> subtasks = new HashMap<>();

        for (Task task : tasks){
            subtasks.put(task.getId(),
                    subtaskSvc.getSubtasksByTaskId(task.getId()));
        }

        model.addAttribute("projectId", projectId);
        model.addAttribute("subprojectId", subprojectId);
        model.addAttribute("tasks", tasks);
        model.addAttribute("subtasks", subtasks);

        return "tasks";

    }

    @PostMapping("/projects/{projectId}/subprojects/{subprojectId}/tasks")
    public String createTask(@PathVariable int projectId,
                             @PathVariable int subprojectId,
                             @RequestParam String name){

        taskSvc.createTask(name, subprojectId);

        return "redirect:/projects/" + projectId
                + "/subprojects/" + subprojectId;
    }

    @PostMapping("/projects/{projectId}/subprojects/{subprojectId}/tasks/{taskId}/subtasks")
    public String createSubtask(@PathVariable int projectId,
                                @PathVariable int subprojectId,
                                @PathVariable int taskId,
                                @RequestParam String name){
        subtaskSvc.createSubtask(name, taskId);

        return "redirect:/projects/" + projectId
                + "/subprojects/" + subprojectId;
    }
}

