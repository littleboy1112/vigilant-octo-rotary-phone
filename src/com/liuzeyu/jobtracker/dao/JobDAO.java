package com.liuzeyu.jobtracker.dao;

import com.liuzeyu.jobtracker.model.Job;
import com.liuzeyu.jobtracker.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobDAO {

    // 添加岗位
    public int addJob(Job job) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int id = -1;
        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO jobs (company_name, job_name, salary, requirements, location, post_date, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, job.getCompanyName());
            pstmt.setString(2, job.getJobName());
            pstmt.setString(3, job.getSalary());
            pstmt.setString(4, job.getRequirements());
            pstmt.setString(5, job.getLocation());
            pstmt.setString(6, job.getPostDate());
            pstmt.setString(7, job.getStatus());
            
            pstmt.executeUpdate();
            rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                id = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return id;
    }

    // 获取所有岗位
    public List<Job> getAllJobs() {
        List<Job> jobs = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            stmt = conn.createStatement();
            String sql = "SELECT * FROM jobs ORDER BY id DESC";
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setCompanyName(rs.getString("company_name"));
                job.setJobName(rs.getString("job_name"));
                job.setSalary(rs.getString("salary"));
                job.setRequirements(rs.getString("requirements"));
                job.setLocation(rs.getString("location"));
                job.setPostDate(rs.getString("post_date"));
                job.setStatus(rs.getString("status"));
                jobs.add(job);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, stmt, rs);
        }
        return jobs;
    }

    // 根据ID查询岗位
    public Job getJobById(int id) {
        Job job = null;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM jobs WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                job = new Job();
                job.setId(rs.getInt("id"));
                job.setCompanyName(rs.getString("company_name"));
                job.setJobName(rs.getString("job_name"));
                job.setSalary(rs.getString("salary"));
                job.setRequirements(rs.getString("requirements"));
                job.setLocation(rs.getString("location"));
                job.setPostDate(rs.getString("post_date"));
                job.setStatus(rs.getString("status"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return job;
    }

    // 更新岗位信息
    public boolean updateJob(Job job) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE jobs SET company_name=?, job_name=?, salary=?, requirements=?, location=?, post_date=?, status=? WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, job.getCompanyName());
            pstmt.setString(2, job.getJobName());
            pstmt.setString(3, job.getSalary());
            pstmt.setString(4, job.getRequirements());
            pstmt.setString(5, job.getLocation());
            pstmt.setString(6, job.getPostDate());
            pstmt.setString(7, job.getStatus());
            pstmt.setInt(8, job.getId());
            
            int rows = pstmt.executeUpdate();
            success = rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
        return success;
    }

    // 删除岗位
    public boolean deleteJob(int id) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "DELETE FROM jobs WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            
            int rows = pstmt.executeUpdate();
            success = rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
        return success;
    }

    // 筛选查询
    public List<Job> searchJobs(String companyName, String jobName, String location, String status) {
        List<Job> jobs = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            StringBuilder sql = new StringBuilder("SELECT * FROM jobs WHERE 1=1");
            
            if (companyName != null && !companyName.isEmpty()) {
                sql.append(" AND company_name LIKE ?");
            }
            if (jobName != null && !jobName.isEmpty()) {
                sql.append(" AND job_name LIKE ?");
            }
            if (location != null && !location.isEmpty()) {
                sql.append(" AND location LIKE ?");
            }
            if (status != null && !status.isEmpty() && !status.equals("全部")) {
                sql.append(" AND status = ?");
            }
            
            sql.append(" ORDER BY id DESC");
            
            pstmt = conn.prepareStatement(sql.toString());
            int index = 1;
            
            if (companyName != null && !companyName.isEmpty()) {
                pstmt.setString(index++, "%" + companyName + "%");
            }
            if (jobName != null && !jobName.isEmpty()) {
                pstmt.setString(index++, "%" + jobName + "%");
            }
            if (location != null && !location.isEmpty()) {
                pstmt.setString(index++, "%" + location + "%");
            }
            if (status != null && !status.isEmpty() && !status.equals("全部")) {
                pstmt.setString(index++, status);
            }
            
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setCompanyName(rs.getString("company_name"));
                job.setJobName(rs.getString("job_name"));
                job.setSalary(rs.getString("salary"));
                job.setRequirements(rs.getString("requirements"));
                job.setLocation(rs.getString("location"));
                job.setPostDate(rs.getString("post_date"));
                job.setStatus(rs.getString("status"));
                jobs.add(job);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return jobs;
    }
}