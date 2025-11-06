package com.liuzeyu.jobtracker.model;

import java.io.Serializable;

public class Job implements Serializable {
    private int id;
    private String companyName; // 企业名称
    private String jobName;     // 岗位名称
    private String salary;      // 薪资
    private String requirements; // 具体要求
    private String location;    // 工作地点
    private String postDate;    // 发布日期
    private String status;      // 应聘状态（如：已投递、待面试、已录用等）

    // 构造方法
    public Job() {
    }

    public Job(int id, String companyName, String jobName, String salary, String requirements, String location, String postDate, String status) {
        this.id = id;
        this.companyName = companyName;
        this.jobName = jobName;
        this.salary = salary;
        this.requirements = requirements;
        this.location = location;
        this.postDate = postDate;
        this.status = status;
    }

    // getter和setter方法
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getJobName() {
        return jobName;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getRequirements() {
        return requirements;
    }

    public void setRequirements(String requirements) {
        this.requirements = requirements;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getPostDate() {
        return postDate;
    }

    public void setPostDate(String postDate) {
        this.postDate = postDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Job{" +
                "id=" + id +
                ", companyName='" + companyName + '\'' +
                ", jobName='" + jobName + '\'' +
                ", salary='" + salary + '\'' +
                ", requirements='" + requirements + '\'' +
                ", location='" + location + '\'' +
                ", postDate='" + postDate + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}