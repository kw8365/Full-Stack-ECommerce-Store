package com.ufund.api.ufundapi.Persistence;

import java.io.IOException;

public interface NeedsLogDAO {
    /**
     * Retrieves NeedsLog
     * 
     * @return An array of Strings, may be empty
     * 
     * @throws IOException if an issue with underlying storage
     */
    String[] getNeedsLog() throws IOException;

    /**
     * Creates and saves a message for Needs Logs
     * 
     * @param message message to be create
     *
     * @return message if successful, false otherwise 
     * 
     * @throws IOException if an issue with underlying storage
     */
    String createNeedsLog (String message) throws IOException;
}