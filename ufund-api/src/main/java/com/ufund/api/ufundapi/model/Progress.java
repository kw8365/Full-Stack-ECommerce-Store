package com.ufund.api.ufundapi.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Progress {

    @JsonProperty("total")
    private double total;
    @JsonProperty("goal")
    private double goal;

    public Progress(@JsonProperty("total") double total, @JsonProperty("goal") double goal) {
        this.total = total;
        this.goal = goal;
    }

    public double getTotal() {
        return this.total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public double getGoal(){
        return this.goal;
    }

    public void setGoal(double goal){
        this.goal = goal;
    }
}

