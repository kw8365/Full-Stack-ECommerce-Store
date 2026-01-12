package com.ufund.api.ufundapi.Persistence;

import java.io.File;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Progress;

@Component
public class ProgressFileDAO implements ProgressDAO{

    private final String filename;
    private final ObjectMapper objectMapper;


    public ProgressFileDAO(@Value("${total.file}") String filename, ObjectMapper objectMapper) {
        this.filename = filename;
        this.objectMapper = objectMapper;
    }

    @Override
    public double getTotal() throws IOException {
        try {
            Progress progressObj = objectMapper.readValue(new File(filename), Progress.class);
            return progressObj.getTotal();
        } catch (IOException e) {
            return 0; // Or handle differently
        }
    }

    @Override
    public void updateTotal(double newTotal) throws IOException {
        Progress progressObj = new Progress(Math.round(newTotal*100)/100,getGoal());
        objectMapper.writeValue(new File(filename), progressObj);
    } 

    @Override
    public void addToTotal(double add) throws IOException {
        updateTotal(getTotal()+add);
    }

    @Override
    public double getGoal() throws IOException {
        try {
            Progress progressObj = objectMapper.readValue(new File(filename), Progress.class);
            return progressObj.getGoal();
        } catch (IOException e) {
            return 0; // Or handle differently
        }        
    }

    @Override
    public void setGoal(double goal) throws IOException {
        Progress progressObj = new Progress(goal,getGoal());
        objectMapper.writeValue(new File(filename), progressObj);
    }

    @Override
    public Progress getProgress() throws IOException {
        File file = new File(filename);
        return objectMapper.readValue(file, Progress.class);
    }
}
