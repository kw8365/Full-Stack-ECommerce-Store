package com.ufund.api.ufundapi.Persistence;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class NeedsLogFileDAO implements NeedsLogDAO{
    // Made comment to avoid warning;
    // Unused Declaration 
    // private static final Logger LOG = Logger.getLogger(NeedsFileDAO.class.getName());
    Map<Integer, String> needsLog;   // Provides a local cache of the need objects
    // so that we don't need to read from the file
    // each time
    private ObjectMapper objectMapper;  // Provides conversion between Hero
    // objects and JSON text format written
    // to the file
    private int nextId;  // The next Id to assign to a new need
    private String filename;    // Filename to read from and write to

    /**
     * Creates a Need File Data Access Object
     *
     * @param filename Filename to read from and write to
     * @param objectMapper Provides JSON Object to/from Java Object
     * serialization and deserialization
     *
     * @throws IOException when file cannot be accessed or read from
     */
    public NeedsLogFileDAO(@Value("${needsLog.file}") String filename, ObjectMapper objectMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objectMapper;
        load();  // load the Needs from the file
    }

    /**
     * Retrieves all Needs
     * 
     * @return An array of Need objects, may be empty
     * 
     * @throws IOException if an issue with underlying storage
     */
    @Override
public String[] getNeedsLog() throws IOException {
        synchronized (needsLog) {
            return getNeedsLogArray();
        }
    }

    @Override
public String createNeedsLog(String message) throws IOException {
        synchronized (needsLog) {
            // We create a new hero object because the id field is immutable
            // and we need to assign the next unique id
            String newMessage = message;
            needsLog.put(nextId, newMessage);
            save(); // may throw an IOException
            nextId++;
            return message;
        }
    }

    /**
     * Generates an array of Needs from the tree map
     *
     * @return The array of Needs, may be empty
     */
    private String[] getNeedsLogArray() {
        return getNeedsLogArray(null);
    }
    
    /**
     * Generates an array of Needs from the tree map for any Needs that contains
     * the text specified by containsText
     *
     * If containsText is null, the array contains all of the Needs in the tree
     * map
     *
     * @return The array of Needs, may be empty
     */
    private String[] getNeedsLogArray(String containsText) { // if containsText == null, no filter
        ArrayList<String> needsLogArrayList = new ArrayList<>();

        for (String needLog : needsLog.values()) {
            if (containsText == null) {
                needsLogArrayList.add(needLog);
            }
        }

        String[] needsLogArray = new String[needsLogArrayList.size()];
        needsLogArrayList.toArray(needsLogArray);
        return needsLogArray;
    }

    /**
     * Saves the Needs from the map into the file as an array of JSON objects
     *
     * @return true if the Needs were written successfully
     *
     * @throws IOException when file cannot be accessed or written to
     */
    private boolean save() throws IOException {
        String[] needsLogArray = getNeedsLogArray();

        // Serializes the Java Objects to JSON objects into the file
        // writeValue will thrown an IOException if there is an issue
        // with the file or reading from the file
        objectMapper.writeValue(new File(filename), needsLogArray);
        return true;
    }

    /**
     * Loads Need from the JSON file into the map
     *
     * Also sets next id to one more than the greatest id found in the file
     *
     * @return true if the file was read successfully
     *
     * @throws IOException when file cannot be accessed or read from
     */
    private boolean load() throws IOException {
        needsLog = new TreeMap<>();
        int track = 0;

        // Deserializes the JSON objects from the file into an array of heroes
        // readValue will throw an IOException if there's an issue with the file
        // or reading from the file
        String[] needsLogArray = objectMapper.readValue(new File(filename), String[].class);

        for (String needLog : needsLogArray) {
            needsLog.put(track, needLog);
            track++;
        }
        // Make the next id one greater than the maximum from the file
        this.nextId = track;
        return true;
    }
}