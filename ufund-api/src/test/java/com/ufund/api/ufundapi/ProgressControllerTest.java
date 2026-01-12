package com.ufund.api.ufundapi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.ufund.api.ufundapi.Persistence.ProgressDAO;
import com.ufund.api.ufundapi.controller.ProgressController;
import com.ufund.api.ufundapi.model.Progress;

@Tag("Controller-tier")
public class ProgressControllerTest {
    @Mock
    private ProgressDAO mockProgressDAO;

    @InjectMocks
    private ProgressController progressController;

    private Progress testProgress;
    private final double testTotal = 2000.0;
    private final double testGoal = 50000.0;

    @BeforeEach
    public void setupProgressController() {
        MockitoAnnotations.openMocks(this);
        testProgress = new Progress(testTotal, testGoal);
    }

    // Constructor Test
    @Test
    public void testProgressControllerConstructor() {
        ProgressController controller = new ProgressController(mockProgressDAO);
        assertNotNull(controller);
    }

    // getProgress Tests
    @Test
    public void testGetProgress() throws IOException {
        when(mockProgressDAO.getProgress()).thenReturn(testProgress);
        ResponseEntity<Progress> response = progressController.getProgress();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(testProgress, response.getBody());
    }

    // getTotal Tests
    @Test
    public void testGetTotal() throws IOException {
        when(mockProgressDAO.getTotal()).thenReturn(testTotal);
        ResponseEntity<Double> response = progressController.getTotal();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(testTotal, response.getBody());
    }

    // getGoal Tests
    @Test
    public void testGetGoal() throws IOException {
        when(mockProgressDAO.getGoal()).thenReturn(testGoal);
        ResponseEntity<Double> response = progressController.getGoal();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(testGoal, response.getBody());
    }

}
