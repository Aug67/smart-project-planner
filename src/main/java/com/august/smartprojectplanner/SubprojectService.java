package com.august.smartprojectplanner;

import java.util.*;

import org.springframework.stereotype.Service;



    @Service
    public class SubprojectService{

        private final SubprojectRepository subprojectRepo;


        public SubprojectService(SubprojectRepository subprojectRepo){
            this.subprojectRepo = subprojectRepo;
        }



        public void createSubproject(String name, int projectId){

            subprojectRepo.save(name, projectId);

        }

        public List<Subproject> getSubprojectsByProjectId(int projectId){

            return subprojectRepo.findByProjectId(projectId);

        }








    }


