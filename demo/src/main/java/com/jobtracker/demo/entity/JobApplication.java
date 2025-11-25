package com.jobtracker.demo.entity;

public class JobApplication {
    public Long id;
    public String companyName;
    public String jobTitle;

    public JobApplication(){
    }

    public JobApplication (Long id, String companyName, String jobTitle){
        this.id = id;
        this.companyName = companyName;
        this.jobTitle = jobTitle;
    }

    public Long getId(){
        return id;
    }

    public String getCompanyName(){
        return companyName;
    }

    public String getJobTitle(){
        return jobTitle;
    }

    public void setId(Long id){
        this.id = id;
    }

    public void setCompanyName(String companyName){
        this.companyName = companyName;
    }

    public void setJobTitle(String jobTitle){
        this.jobTitle = jobTitle;
    }
}
