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

import com.ufund.api.ufundapi.Persistence.NeedsLogDAO;
import com.ufund.api.ufundapi.controller.NeedsLogController;

@Tag("Controller-tier")
public class NeedsLogControllerTest {
    @Mock
    private NeedsLogDAO mockNeedsLogDAO;

    @InjectMocks
    private NeedsLogController needsLogController;

    private String testLogMessage = "Test log message";
    private String[] testLogMessages = {"Message 1", "Message 2", "Message 3"};

    @BeforeEach
    public void setupNeedsLogController() {
        MockitoAnnotations.openMocks(this);
    }

    // Constructor Test
    @Test
    public void testNeedsLogControllerConstructor() {
        NeedsLogController controller = new NeedsLogController(mockNeedsLogDAO);
        assertNotNull(controller);
    }

    // getNeedsLog Tests
    @Test
    public void testGetNeedsLog() throws IOException {
        when(mockNeedsLogDAO.getNeedsLog()).thenReturn(testLogMessages);
        ResponseEntity<String[]> response = needsLogController.getNeedsLog();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(testLogMessages, response.getBody());
    }

    @Test
    public void testGetNeedsLogNotFound() throws IOException {
        when(mockNeedsLogDAO.getNeedsLog()).thenReturn(null);
        ResponseEntity<String[]> response = needsLogController.getNeedsLog();
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    // createNeedLog Tests
    @Test
    public void testCreateNeedLog() throws IOException {
        when(mockNeedsLogDAO.createNeedsLog(testLogMessage)).thenReturn(testLogMessage);
        ResponseEntity<String> response = needsLogController.createNeedLog(testLogMessage);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(testLogMessage, response.getBody());
    }
}