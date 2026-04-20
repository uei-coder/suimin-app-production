package com.example.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.app.domain.SleepRecord;
import com.example.app.mapper.SleepMapper;


@RestController
@RequestMapping("/api/sleep")
@CrossOrigin(origins = "http://localhost:5173")
public class SleepApiController {

    @Autowired
    private SleepMapper sleepMapper;
 
    @GetMapping
    public List<SleepRecord> getAllRecords() {
        return sleepMapper.findAll();
    }

   
    @PostMapping
    public void save(@RequestBody SleepRecord record) {
        sleepMapper.save(record);
    }

  
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        sleepMapper.delete(id);
    }
}