package com.august.smartprojectplanner;

public class Subproject {

    private int id;
    private String name;
    private int projectId;


    public Subproject(int id, String name, int projectId){
        this.id = id;
        this.name = name;
        this.projectId = projectId;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public int getProjectId(){
        return projectId;
    }


}
