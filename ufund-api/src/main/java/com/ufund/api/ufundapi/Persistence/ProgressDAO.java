package com.ufund.api.ufundapi.Persistence;
import java.io.IOException;

import org.springframework.stereotype.Service;

import com.ufund.api.ufundapi.model.Progress;

@Service
public interface ProgressDAO {

    public double getTotal() throws IOException;

    public void updateTotal(double newTotal) throws IOException;

    public double getGoal() throws IOException;

    public void addToTotal(double add) throws IOException;

    public void setGoal(double goal) throws IOException;

    public Progress getProgress() throws IOException;
}
