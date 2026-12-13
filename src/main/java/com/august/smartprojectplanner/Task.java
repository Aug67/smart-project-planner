package com.august.smartprojectplanner;

public class Task {

    private int id;
    private String name;
    private int subprojectId;

    public Task(int id, String name, int subprojectId){
        this.id = id;
        this.name = name;
        this.subprojectId = subprojectId;
    }


    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public int getSubprojectId(){
        return subprojectId;
    }





}
