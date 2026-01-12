package com.ufund.api.ufundapi.controller;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ufund.api.ufundapi.Persistence.NeedsLogDAO;

@RestController
@RequestMapping("NeedsLog")
public class NeedsLogController {
    private static final Logger LOG = Logger.getLogger(NeedsController.class.getName());
    private NeedsLogDAO needsLogDAO;

    /**
     * Creates a REST API controller to reponds to requests
     * @param needsLogDao The message string for CRUD operations
     * This dependency is injected by the Spring Framework
     */
    public NeedsLogController(NeedsLogDAO needsLogDao) {
        this.needsLogDAO = needsLogDao;
    }

    /**
     * Responds to the GET request for all Needs
     * 
     * @return ResponseEntity with array of Need objects (may be empty) and
     * HTTP status of OK
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @GetMapping("")
    public ResponseEntity<String[]> getNeedsLog() {
        LOG.info("GET /NeedsLog");
        try {
            String[] needsLog = needsLogDAO.getNeedsLog();
            if (needsLog != null)
                return new ResponseEntity<>(needsLog,HttpStatus.OK);
            else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        catch(IOException e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Creates a Need with the provided need object
     * 
     * @param needLog - The message to send
     * 
     * @return ResponseEntity with created message string and HTTP status of CREATED
     * ResponseEntity with HTTP status of CONFLICT message already exists
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR if doesnt exist
     */
    @PostMapping("")
    public ResponseEntity<String> createNeedLog(@RequestBody String needLog) {
        LOG.info("POST /NeedsLog " + needLog);
        try {
            String newNeedLog = needsLogDAO.createNeedsLog(needLog);
            if (newNeedLog != null)
                return new ResponseEntity<>(newNeedLog, HttpStatus.CREATED);
            else
                return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
        catch(Exception e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
