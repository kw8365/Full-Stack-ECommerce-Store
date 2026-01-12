package com.ufund.api.ufundapi.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ufund.api.ufundapi.Persistence.ProgressDAO;
import com.ufund.api.ufundapi.model.Progress;

@RestController
@RequestMapping("progress")
public class ProgressController {

    private final ProgressDAO progressDao;

    @Autowired
    public ProgressController(ProgressDAO progressDao) {
        this.progressDao = progressDao;
    }

    @GetMapping("")
    public ResponseEntity<Progress> getProgress() throws IOException {
        return new ResponseEntity<>(progressDao.getProgress(),HttpStatus.OK);
    }

    @GetMapping("/total")
    public ResponseEntity<Double> getTotal() throws IOException {
        return new ResponseEntity<>(progressDao.getTotal(),HttpStatus.OK);
    }

    @GetMapping("/goal")
    public ResponseEntity<Double> getGoal() throws IOException {
        return new ResponseEntity<>(progressDao.getGoal(),HttpStatus.OK);
    }
}
