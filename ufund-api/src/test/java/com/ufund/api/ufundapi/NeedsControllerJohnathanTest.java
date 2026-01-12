package com.ufund.api.ufundapi;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.mockito.Mockito.when;

import com.ufund.api.ufundapi.Persistence.NeedsDAO;
import com.ufund.api.ufundapi.controller.NeedsController;
import com.ufund.api.ufundapi.model.Need;

@Tag("Controller-tier")
public class NeedsControllerJohnathanTest {
    @Mock
    private NeedsDAO needsDAO;

    @InjectMocks
    private NeedsController needsController;

    private Need testNeed;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        testNeed = new Need(100, "Test Need", 10.99, 5, "Test Type");
    }

    // Constructor Test
    @Test
    public void testNeedsControllerConstructor() {
        NeedsController controller = new NeedsController(needsDAO);
        assertNotNull(controller);
    }

    // getNeed Tests
    @Test
    public void testGetNeed() throws IOException {
        when(needsDAO.getNeed(100)).thenReturn(testNeed);
        ResponseEntity<Need> response = needsController.getNeed(100);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(testNeed, response.getBody());
    }

    @Test
    public void testGetNeedNotFound() throws IOException {
        when(needsDAO.getNeed(100)).thenReturn(null);
        ResponseEntity<Need> response = needsController.getNeed(100);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testGetNeedHandleException() throws IOException {
        when(needsDAO.getNeed(100)).thenThrow(new IOException());
        ResponseEntity<Need> response = needsController.getNeed(100);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    // getNeeds Tests
    @Test
    public void testGetNeeds() throws IOException {
        Need[] needs = new Need[]{testNeed};
        when(needsDAO.getNeeds()).thenReturn(needs);

        ResponseEntity<Need[]> response = needsController.getNeeds();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(needs, response.getBody());
    }

    @Test
    public void testGetNeedsHandleException() throws IOException {
        when(needsDAO.getNeeds()).thenThrow(new IOException());
        ResponseEntity<Need[]> response = needsController.getNeeds();
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    // searchNeeds Tests
    @Test
    public void testSearchNeeds() throws IOException {
        String searchString = "Test";
        Need[] needs = new Need[]{testNeed};
        when(needsDAO.findNeeds(searchString)).thenReturn(needs);
        ResponseEntity<Need[]> response = needsController.searchNeeds(searchString);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(needs, response.getBody());
    }

    @Test
    public void testSearchNeedsEmpty() throws IOException {
        String searchString = "Nonexistent";
        when(needsDAO.findNeeds(searchString)).thenReturn(new Need[0]);
        ResponseEntity<Need[]> response = needsController.searchNeeds(searchString);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(0, response.getBody().length);
    }

    @Test
    public void testSearchNeedsHandleException() throws IOException {
        String searchString = "Test";
        when(needsDAO.findNeeds(searchString)).thenThrow(new IOException());
        ResponseEntity<Need[]> response = needsController.searchNeeds(searchString);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    // createNeed Tests
    @Test
    public void testCreateNeed() throws IOException {
        when(needsDAO.createNeed(testNeed)).thenReturn(testNeed);
        ResponseEntity<Need> response = needsController.createNeed(testNeed);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(testNeed, response.getBody());
    }

    @Test
    public void testCreateNeedConflict() throws IOException {
        when(needsDAO.createNeed(testNeed)).thenReturn(null);
        ResponseEntity<Need> response = needsController.createNeed(testNeed);
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
    }

    @Test
    public void testCreateNeedHandleException() throws IOException {
        when(needsDAO.createNeed(testNeed)).thenThrow(new IOException());
        ResponseEntity<Need> response = needsController.createNeed(testNeed);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    // updateNeed Tests
    @Test
    public void testUpdateNeed() throws IOException {
        when(needsDAO.updateNeed(testNeed)).thenReturn(testNeed);
        ResponseEntity<Need> response = needsController.updateNeed(testNeed);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(testNeed, response.getBody());
    }

    @Test
    public void testUpdateNeedNotFound() throws IOException {
        when(needsDAO.updateNeed(testNeed)).thenReturn(null);
        ResponseEntity<Need> response = needsController.updateNeed(testNeed);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testUpdateNeedHandleException() throws IOException {
        when(needsDAO.updateNeed(testNeed)).thenThrow(new IOException());
        ResponseEntity<Need> response = needsController.updateNeed(testNeed);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    // deleteNeed Tests
    @Test
    public void testDeleteNeed() throws IOException {
        when(needsDAO.deleteNeed(100)).thenReturn(true);
        ResponseEntity<Need> response = needsController.deleteNeed(100);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}
