package com.ufund.api.ufundapi;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.ufund.api.ufundapi.model.Need;

@Tag("Model-Tier")
public class NeedsTestArturo {
    private Need testNeed;

    @BeforeEach
    public void setUp(){
        testNeed = new Need(44, "Narcan", 1, 40, "Used to assist in case of an opioid overdose.");
    }

    // The next following tests will test the preformance
    // of the getters of the Need class
    @Test
    public void testGetId(){
        // Setup
        int expected = 44;

        // invoke
        int actual = testNeed.getId();

        // Assert
        assertEquals(expected, actual);
    }

    @Test
    public void testGetName(){
        // Setup
        String expected = "Narcan";

        // invoke
        String actual = testNeed.getName();

        // Assert
        assertEquals(expected, actual);
    }

    @Test
    public void testGetCost(){
        // Setup
        double expected = 1;

        // invoke
        double actual = testNeed.getCost();

        // Assert
        assertEquals(expected, actual);
    }

    @Test
    public void testGetPriority(){
        // Setup
        int expected = 40;

        // invoke
        int actual = testNeed.getPriority();

        // Assert
        assertEquals(expected, actual);
    }

    @Test
    public void testGetType(){
        // Setup
        String expected = "Used to assist in case of an opioid overdose.";

        // invoke
        String actual = testNeed.getDescription();

        // Assert
        assertEquals(expected, actual);
    }


    // The next following tests will test the preformance
    // of the setters of the Need class
    @Test
    public void testsetName(){
        // Setup
        String expected = "Nicotine";

        // invoke
        testNeed.setName(expected);
        String actual = testNeed.getName();

        // Assert
        assertEquals(expected, actual);
    }

    @Test
    public void testSetCost(){
        // Setup
        int expected = 100;

        // invoke
        testNeed.setCost(expected);
        double actual = testNeed.getCost();

        // Assert
        assertEquals(expected, actual);
    }

    @Test
    public void testSetPriority(){
        // Setup
        int expected = 3;

        // invoke
        testNeed.setPrioirity(expected);
        int actual = testNeed.getPriority();

        // Assert
        assertEquals(expected, actual); 
    }

    @Test
    public void testSetType(){
        // Setup
        String expected = "blah blah blah.";

        // invoke
        testNeed.setDescription(expected);
        String actual = testNeed.getDescription();


        // Assert
        assertEquals(expected, actual);
    }

    @Test 
    public void testEqualsTrue(){
        // Setup
        boolean expected = true;
        Need equalNeed = new Need(44, "Narcan", 1, 40, "Used to assist in case of an opioid overdose.");

        // invoke
        boolean actual = testNeed.equals(equalNeed);


        // Assert
        assertEquals(expected, actual);
    }




}