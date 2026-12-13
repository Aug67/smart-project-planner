package com.august.smartprojectplanner;

public class Subtask {

    private int id;
    private String name;
    private int taskId;

    public Subtask(int id, String name, int taskId){
        this.id = id;
        this.name = name;
        this.taskId = taskId;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public int getTaskId(){
        return taskId;
    }


}
