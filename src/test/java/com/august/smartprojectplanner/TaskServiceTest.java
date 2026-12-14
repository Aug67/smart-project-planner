package com.august.smartprojectplanner;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;


public class TaskServiceTest {

    @Test
    void testCreateTask(){

        TaskRepository taskRepo = Mockito.mock(TaskRepository.class);

        TaskService taskSvc = new TaskService(taskRepo);

        taskSvc.createTask("Testopgave", 1);

        Mockito.verify(taskRepo).save("Testopgave", 1);



    }



}
