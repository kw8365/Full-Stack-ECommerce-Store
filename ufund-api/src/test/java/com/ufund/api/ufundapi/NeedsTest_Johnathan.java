package com.ufund.api.ufundapi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.ufund.api.ufundapi.model.Need;

@Tag("Model-tier")
public class NeedsTest_Johnathan {
    private Need need;

    @BeforeEach
    void setUp() {
        need = new Need(333, "Nicotine",20 ,1, "Nicotine Recovery");
    }

    @Test
    void testConstructor() {
        assertEquals(333, need.getId());
        assertEquals("Nicotine", need.getName());
        assertEquals(1, need.getPriority());
        assertEquals(20, need.getCost());
        assertEquals("Nicotine Recovery", need.getDescription());
    }


    @Test
    void testSetName() {
        need.setName("Narcan 2ct");
        assertEquals("Narcan 2ct", need.getName());
    }
}
