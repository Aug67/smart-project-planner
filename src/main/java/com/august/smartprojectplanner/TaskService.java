package com.august.smartprojectplanner;

import java.util.*;

import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepository taskRepo;

    public TaskService(TaskRepository taskRepo){
        this.taskRepo = taskRepo;
    }


    public void createTask(String name, int subprojectId){
        taskRepo.save(name, subprojectId);
    }

    public List<Task> getTasksBySubprojectId(int subprojectId){
        return taskRepo.findBySubprojectId(subprojectId);
    }



}
