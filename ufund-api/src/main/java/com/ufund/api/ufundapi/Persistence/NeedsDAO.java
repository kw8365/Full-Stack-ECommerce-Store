package com.ufund.api.ufundapi.Persistence;

import java.io.IOException;

import com.ufund.api.ufundapi.model.Need;

public interface NeedsDAO {
    /**
     * Retrieves all Needs
     * 
     * @return An array of Need objects, may be empty
     * 
     * @throws IOException if an issue with underlying storage
     */
    Need[] getNeeds() throws IOException;

    /**
     * Retrieves a Need with the given id
     * 
     * @param id The id of the {@link Need need} to get
     * 
     * @return a Need object with the matching id
     * 
     * null if no Need with a matching id is found
     * 
     * @throws IOException if an issue with underlying storage
     */
    Need getNeed(int id) throws IOException;

    /**
     * Creates and saves a Need
     * 
     * @param need Need object to be created and saved
     * 
     * The id of the Need object is ignored and a new uniqe id is assigned
     *
     * @return new Need if successful, false otherwise 
     * 
     * @throws IOException if an issue with underlying storage
     */
    Need createNeed(Need need) throws IOException;
    
    /**
     * Updates and saves a Need
     * 
     * @param need Need object to be updated and saved
     * 
     * @return updated need if successful, null if
     * need could not be found
     * 
     * @throws IOException if underlying storage cannot be accessed
     */
    Need updateNeed(Need need) throws IOException;
    
    /**
     * Deletes a Need with the given id
     * 
     * @param id The id of the Need
     * 
     * @return true if the Need was deleted
     * 
     * false if hero with the given id does not exist
     * 
     * @throws IOException if underlying storage cannot be accessed
     */
    boolean deleteNeed(int id) throws IOException;
    
    
    /**
     * Finds all Needs whose name contains the given text
     * 
     * @param containsText The text to match against
     * 
     * @return An array of Need whose nemes contains the given text, may be empty
     * 
     * @throws IOException if an issue with underlying storage
     */
    Need[] findNeeds(String containsText) throws IOException;
}
