package com.ufund.api.ufundapi;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.io.IOException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.ufund.api.ufundapi.Persistence.NeedsFileDAO;
import com.ufund.api.ufundapi.model.Need;


@Tag("Persistence-tier")
public class NeedsFileDAOTest {
    NeedsFileDAO testNeedsFileDAO;
    Need[] testNeeds;


    @BeforeEach
    public void setupHeroFileDAO() throws IOException {
        ObjectMapper mockObjectMapper = mock(ObjectMapper.class);

        testNeeds = new Need[3];
        testNeeds[0] = new Need(1, "Need 1", 1, 5, "Placeholder 1");
        testNeeds[1] = new Need(2, "Need 2", 2, 10, "Placeholder 2");
        testNeeds[2] = new Need(3, "Need 3", 3, 15, "Placeholder 3");

        when(mockObjectMapper
            .readValue(new File("doesnt_matter.txt"),Need[].class))
                .thenReturn(testNeeds);

        testNeedsFileDAO = new NeedsFileDAO("doesnt_matter.txt",mockObjectMapper);
    }

    @Test
    public void testGetNeeds(){
        // invoke
        Need[] actual = testNeedsFileDAO.getNeeds();

        // Analyze
        assertArrayEquals(testNeeds, actual);
    }

    @Test
    public void testFindNeeds(){
        // setup
        Need[] expected = {new Need(2, "Need 2", 2, 10, "Placeholder 2")};

        // invoke
        Need[] actual = testNeedsFileDAO.findNeeds("2");

        // Analyze
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testGetNeed(){
        // setup
        Need expected = new Need(1, "Need 1", 1, 5, "Placeholder 1");
        
        // invoke
        Need actual = testNeedsFileDAO.getNeed(1);

        // Analyze
        assertEquals(expected, actual);
    }

    @Test
    public void testCreateNeed() throws IOException{
        // setup
        Need expected = new Need(4, "Need 4", 3, 5, "Placeholder 4");
        
        // invoke
        Need actual = testNeedsFileDAO.createNeed(new Need(0,"Need 4", 3, 5, "Placeholder 4"));

        // Analyze
        assertEquals(expected, actual);
    }


}
