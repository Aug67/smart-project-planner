package com.august.smartprojectplanner;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;




@Controller
public class ProjectController {

    private final ProjectService projectSvc;


    public ProjectController(ProjectService projectSvc){
        this.projectSvc = projectSvc;
    }


    @GetMapping("/")
    public String showProjects(Model model){
        model.addAttribute("projects", projectSvc.getAllProjects());
        return "projects";
    }

    @PostMapping("/projects")
    public String createProject(@RequestParam String name){
        projectSvc.createProject(name);
        return "redirect:/";
    }



}
