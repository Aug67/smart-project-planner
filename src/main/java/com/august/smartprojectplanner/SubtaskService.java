package com.august.smartprojectplanner;

import java.util.*;

import org.springframework.stereotype.Service;


@Service
public class SubtaskService {

    private final SubtaskRepository subtaskRepo;

    public SubtaskService(SubtaskRepository subtaskRepo){
        this.subtaskRepo = subtaskRepo;
    }

    public void createSubtask(String name, int taskId){
        subtaskRepo.save(name, taskId);
    }

    public List<Subtask> getSubtasksByTaskId(int taskId){
        return subtaskRepo.findByTaskId(taskId);
    }




}
