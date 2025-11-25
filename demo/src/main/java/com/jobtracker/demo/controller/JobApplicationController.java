package com.jobtracker.demo.controller;

import com.jobtracker.demo.entity.JobApplication;
import org.springframework.web.bind.annotation.*;
import com.jobtracker.demo.service.JobApplicationService;
import com.jobtracker.demo.entity.JobApplication;


import java.util.List;
import java.util.ArrayList;

@RestController
@RequestMapping("/applications")
public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController (JobApplicationService service){
        this.service = service;
    }

    @GetMapping
    public List<JobApplication> getAll() {
        return service.getAll();
    }

    @PostMapping
    public JobApplication create(@RequestBody JobApplication app){
        return service.add(app);
    }
}
