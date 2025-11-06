package com.liuzeyu.jobtracker.controller;

import com.liuzeyu.jobtracker.dao.JobDAO;
import com.liuzeyu.jobtracker.model.Job;

import java.util.List;

public class JobController {
    private JobDAO jobDAO;

    public JobController() {
        this.jobDAO = new JobDAO();
    }

    // 添加岗位
    public int addJob(Job job) {
        return jobDAO.addJob(job);
    }

    // 获取所有岗位
    public List<Job> getAllJobs() {
        return jobDAO.getAllJobs();
    }

    // 根据ID获取岗位
    public Job getJobById(int id) {
        return jobDAO.getJobById(id);
    }

    // 更新岗位
    public boolean updateJob(Job job) {
        return jobDAO.updateJob(job);
    }

    // 删除岗位
    public boolean deleteJob(int id) {
        return jobDAO.deleteJob(id);
    }

    // 搜索岗位
    public List<Job> searchJobs(String companyName, String jobName, String location, String status) {
        return jobDAO.searchJobs(companyName, jobName, location, status);
    }
}