package com.ufund.api.ufundapi.controller;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ufund.api.ufundapi.Persistence.NeedsDAO;
import com.ufund.api.ufundapi.model.Need;

@RestController
@RequestMapping("Needs")
public class NeedsController {
    private static final Logger LOG = Logger.getLogger(NeedsController.class.getName());
    private NeedsDAO needsDAO;

    /**
     * Creates a REST API controller to reponds to requests
     * @param needsDao The Needs Data Access Object for CRUD operations
     * This dependency is injected by the Spring Framework
     */
    public NeedsController(NeedsDAO needsDao) {
        this.needsDAO = needsDao;
    }

    /**
     * Responds to the GET request for a Need with the given id
     * 
     * @param id The id used to locate the Need
     * 
     * @return ResponseEntity with Need object and HTTP status of OK if found
     * ResponseEntity with HTTP status of NOT_FOUND if not found
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @GetMapping("/{id}")
    public ResponseEntity<Need> getNeed(@PathVariable int id) {
        LOG.info("GET /Needs/" + id);
        try {
            Need need = needsDAO.getNeed(id);
            if (need != null)
                return new ResponseEntity<>(need,HttpStatus.OK);
            else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        catch(IOException e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Responds to the GET request for all Needs
     * 
     * @return ResponseEntity with array of Need objects (may be empty) and
     * HTTP status of OK
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @GetMapping("")
    public ResponseEntity<Need[]> getNeeds() {
        LOG.info("GET /Needs");
        try {
            Need[] needs = needsDAO.getNeeds();
            if (needs != null)
                return new ResponseEntity<>(needs,HttpStatus.OK);
            else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        catch(IOException e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Responds to the GET request for all Needs whose name contains
     * the text in name
     * 
     * @param name The name parameter which contains the text used to find the Need
     * 
     * @return ResponseEntity with array of Need objects (may be empty) and
     * HTTP status of OK
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @GetMapping("/")
    public ResponseEntity<Need[]> searchNeeds(@RequestParam String name) {
        LOG.info("GET /Needs/?name="+name);
        try {
            Need[] needs = needsDAO.findNeeds(name);
            return new ResponseEntity<>(needs, HttpStatus.OK);
        }
        catch(Exception e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    /**
     * Creates a Need with the provided need object
     * 
     * @param need - The Need to create
     * 
     * @return ResponseEntity with created Need object and HTTP status of CREATED
     * ResponseEntity with HTTP status of CONFLICT if Need object already exists
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @PostMapping("")
    public ResponseEntity<Need> createNeed(@RequestBody Need need) {
        LOG.info("POST /Needs " + need);

        try {
            Need new_need = needsDAO.createNeed(need);
            if (new_need != null)
                return new ResponseEntity<>(new_need, HttpStatus.CREATED);
            else
                return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
        catch(Exception e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Updates the Need with the provided Need object, if it exists
     * 
     * @param hero The Need to update
     * 
     * @return ResponseEntity with updated Need object and HTTP status of OK if updated
     * ResponseEntity with HTTP status of NOT_FOUND if not found
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @PutMapping("")
    public ResponseEntity<Need> updateNeed(@RequestBody Need need) {
        LOG.info("PUT /Needs " + need);

        // Replace below with your implementation
        try {
            Need new_need = needsDAO.updateNeed(need);
            if (new_need != null)
                return new ResponseEntity<>(new_need, HttpStatus.OK);
            else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        catch(Exception e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Deletes a Need with the given id
     * 
     * @param id The id of the Need to deleted
     * 
     * @return ResponseEntity HTTP status of OK if deleted
     * ResponseEntity with HTTP status of NOT_FOUND if not found
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Need> deleteNeed(@PathVariable int id) {
        LOG.info("DELETE /Needs/" + id);

        try {
            boolean need = needsDAO.deleteNeed(id);
            if (need != true)
                return new ResponseEntity<>(HttpStatus.OK);
            else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        catch(Exception e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}



