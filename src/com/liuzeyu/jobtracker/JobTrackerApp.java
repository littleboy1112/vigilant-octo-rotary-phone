package com.liuzeyu.jobtracker;

import com.liuzeyu.jobtracker.view.JobView;
import com.liuzeyu.jobtracker.util.DBUtil;

import javax.swing.*;

public class JobTrackerApp {
    public static void main(String[] args) {
        // 初始化数据库
        DBUtil.initDatabase();
        
        // 在事件调度线程中启动GUI
        SwingUtilities.invokeLater(() -> {
            JobView view = new JobView();
            view.setVisible(true);
        });
    }
}