package com.august.smartprojectplanner;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;


public class SubtaskServiceTest {


    @Test
    void testCreateSubtask(){

        SubtaskRepository subtaskRepo = Mockito.mock(SubtaskRepository.class);

        SubtaskService subtaskSvc = new SubtaskService(subtaskRepo);

        subtaskSvc.createSubtask("Testdelopgave", 1);

        Mockito.verify(subtaskRepo).save("Testdelopgave", 1);



    }


}
