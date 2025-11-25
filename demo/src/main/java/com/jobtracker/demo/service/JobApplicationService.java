package com.jobtracker.demo.service;

import com.jobtracker.demo.entity.JobApplication;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobApplicationService {

    private final List<JobApplication> applications = new ArrayList<>();
    private Long nextId = 1L;

    public List<JobApplication> getAll(){
        return applications;
    }

    public JobApplication add(JobApplication app) {
        app.setId(nextId++);
        applications.add(app);
        return app;
    }
}
