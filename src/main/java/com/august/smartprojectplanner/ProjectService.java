package com.august.smartprojectplanner;

import org.springframework.stereotype.Service;
import java.util.*;



@Service
public class ProjectService {

    private final ProjectRepository projectRepo;


    public ProjectService(ProjectRepository projectRepo) {
        this.projectRepo = projectRepo;
    }




    public void createProject(String name) {
        projectRepo.save(name);
    }



    public List<Project> getAllProjects(){
        return projectRepo.findAll();
    }




}
