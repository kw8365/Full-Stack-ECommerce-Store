package com.ufund.api.ufundapi.model;

// import static org.mockito.Mockito.description;

import java.util.Objects;

// import java.util.logging.Logger;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Need {
    // Made comment to avoid warning;
    // Unused Declaration 
    // private static final Logger LOG = Logger.getLogger(Needs.class.getName());

    @JsonProperty("id")
    private final int id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("priority") // MEASURED FROM 1-3, highest-lowest respectively
    private int priority;
    @JsonProperty("cost")
    private double cost;
    @JsonProperty("description")
    private String description;

    /**
     * Create a Need with
     *
     * @param id The id of the need
     * @param name The name of the need
     * @param name priority of the need
     * @param cost cost of the need
     * @param description description of the need
     *
     * If a field is not provided in the JSON object, the Java field gets the
     * default Java value, i.e. 0 for int. JsonProperty is used in serialization
     * and deserialization of the JSON object to the Java object in mapping the
     * fields.
     */
    public Need(@JsonProperty("id") int id, @JsonProperty("name") String name,
            @JsonProperty("cost") double cost, @JsonProperty("priority") int priority,
            @JsonProperty("description") String description) {
        this.id = id;
        this.name = name;
        this.cost = cost;
        this.priority = priority;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public double getCost() {
        return cost;
    }

    public String getDescription() {
        return description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public void setPrioirity(int priority) {
        this.priority = priority;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Need){
            Need other = (Need)obj;
            return id == other.id &&
                getId() == other.getId() &&
                getCost() == other.getCost() &&
                getName().equals(other.getName()) &&
                getDescription().equals(other.getDescription());

        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getName(), getCost(), getDescription());
    }

}
