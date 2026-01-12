package com.ufund.api.ufundapi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.Persistence.ProgressFileDAO;
import com.ufund.api.ufundapi.model.Progress;


@Tag("Persistence-tier")
public class ProgressFileDAOTest {
    ProgressFileDAO testProgressFileDAO;
    Progress progress;
    
    @BeforeEach
    public void setupProgressFileDAO() throws IOException {
        ObjectMapper mockObjectMapper = mock(ObjectMapper.class);

        progress = new Progress(500, 10000);

        when(mockObjectMapper.readValue(new File("doesnt_matter.txt"), Progress.class))
            .thenReturn(progress);   

        testProgressFileDAO = new ProgressFileDAO("doesnt_matter.txt",mockObjectMapper);
    }

    @Test
    public void testGetTotal() throws IOException{
        // setup
        double expected = 500;
        
        // invoke
        double actual = testProgressFileDAO.getTotal();

        // assert
        assertEquals(expected, actual);

    }

    @Test
    public void testGetGoal() throws IOException{
        // setup
        double expected = 10000;
        
        // invoke
        double actual = testProgressFileDAO.getGoal();

        // assert
        assertEquals(expected, actual);
    }

    // @Test
    // public void testUpdateTotal() throws IOException{
    //     // setup
    //     double expected = 999;
        
    //     // invoke
    //     testProgressFileDAO.updateTotal(999);
    //     double actual = testProgressFileDAO.getTotal();

    //     // assert
    //     assertEquals(expected, actual);
    // }

    @Test
    public void testGetProgress() throws IOException{
        //invoke
        Progress actual = testProgressFileDAO.getProgress();

        //assert
        assertEquals(progress, actual);
    }


}
