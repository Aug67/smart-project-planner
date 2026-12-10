package com.august.smartprojectplanner;

import java.util.*;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;



import org.springframework.stereotype.Controller;

@Controller
public class SubprojectController {

    private final SubprojectService subprojectSvc;


    public SubprojectController(SubprojectService subprojectSvc){
        this.subprojectSvc = subprojectSvc;
    }



    @GetMapping("/projects/{projectId}")
    public String showSubprojects(@PathVariable int projectId, Model model){

        model.addAttribute("projectId", projectId);

        model.addAttribute("subprojects",
                subprojectSvc.getSubprojectsByProjectId(projectId));

        return "subprojects";
    }


    @PostMapping("/projects/{projectId}/subprojects")
    public String createSubproject(@PathVariable int projectId,
                                   @RequestParam String name){

        subprojectSvc.createSubproject(name, projectId);

        return "redirect:/projects/" + projectId;
    }






}
