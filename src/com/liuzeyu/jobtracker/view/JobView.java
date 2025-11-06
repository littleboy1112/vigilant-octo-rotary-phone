package com.liuzeyu.jobtracker.view;

import com.liuzeyu.jobtracker.controller.JobController;
import com.liuzeyu.jobtracker.model.Job;
import com.liuzeyu.jobtracker.util.DBUtil;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class JobView extends JFrame {
    private JobController jobController;
    private JTable jobTable;
    private DefaultTableModel tableModel;
    private JTextField searchCompanyField, searchJobField, searchLocationField;
    private JComboBox<String> searchStatusComboBox;

    public JobView() {
        super("IT岗位求职记录系统 - 柳泽羽");
        jobController = new JobController();
        initUI();
        initDatabase();
        loadJobs();
    }

    private void initDatabase() {
        DBUtil.initDatabase();
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 顶部面板 - 搜索功能
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBorder(BorderFactory.createTitledBorder("搜索条件"));
        
        searchPanel.add(new JLabel("企业名称:"));
        searchCompanyField = new JTextField(10);
        searchPanel.add(searchCompanyField);
        
        searchPanel.add(new JLabel("岗位名称:"));
        searchJobField = new JTextField(10);
        searchPanel.add(searchJobField);
        
        searchPanel.add(new JLabel("工作地点:"));
        searchLocationField = new JTextField(10);
        searchPanel.add(searchLocationField);
        
        searchPanel.add(new JLabel("状态:"));
        String[] statusOptions = {"全部", "待投递", "已投递", "待面试", "面试中", "已录用", "已拒绝"};
        searchStatusComboBox = new JComboBox<>(statusOptions);
        searchPanel.add(searchStatusComboBox);
        
        JButton searchButton = new JButton("搜索");
        searchButton.addActionListener(e -> searchJobs());
        searchPanel.add(searchButton);
        
        JButton clearButton = new JButton("清空条件");
        clearButton.addActionListener(e -> clearSearchConditions());
        searchPanel.add(clearButton);

        // 中间面板 - 表格
        String[] columnNames = {"ID", "企业名称", "岗位名称", "薪资", "工作地点", "发布日期", "状态", "操作"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 7; // 只有操作列可编辑
            }
        };
        jobTable = new JTable(tableModel);
        jobTable.getColumnModel().getColumn(7).setCellRenderer(new ButtonRenderer());
        jobTable.getColumnModel().getColumn(7).setCellEditor(new ButtonEditor(new JCheckBox()));
        
        JScrollPane scrollPane = new JScrollPane(jobTable);

        // 底部面板 - 按钮
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton addButton = new JButton("添加岗位");
        addButton.addActionListener(e -> showAddJobDialog());
        bottomPanel.add(addButton);
        
        JButton refreshButton = new JButton("刷新列表");
        refreshButton.addActionListener(e -> loadJobs());
        bottomPanel.add(refreshButton);
        
        // 添加版权信息
        JLabel copyrightLabel = new JLabel("© 2024 柳泽羽 - IT岗位求职记录系统");
        bottomPanel.add(copyrightLabel);

        // 添加所有面板到主框架
        add(searchPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadJobs() {
        tableModel.setRowCount(0);
        List<Job> jobs = jobController.getAllJobs();
        for (Job job : jobs) {
            Object[] row = {
                job.getId(),
                job.getCompanyName(),
                job.getJobName(),
                job.getSalary(),
                job.getLocation(),
                job.getPostDate(),
                job.getStatus(),
                "编辑 | 删除"
            };
            tableModel.addRow(row);
        }
    }

    private void searchJobs() {
        String company = searchCompanyField.getText();
        String job = searchJobField.getText();
        String location = searchLocationField.getText();
        String status = (String) searchStatusComboBox.getSelectedItem();
        
        tableModel.setRowCount(0);
        List<Job> jobs = jobController.searchJobs(company, job, location, status);
        for (Job j : jobs) {
            Object[] row = {
                j.getId(),
                j.getCompanyName(),
                j.getJobName(),
                j.getSalary(),
                j.getLocation(),
                j.getPostDate(),
                j.getStatus(),
                "编辑 | 删除"
            };
            tableModel.addRow(row);
        }
    }

    private void clearSearchConditions() {
        searchCompanyField.setText("");
        searchJobField.setText("");
        searchLocationField.setText("");
        searchStatusComboBox.setSelectedIndex(0);
        loadJobs();
    }

    private void showAddJobDialog() {
        JDialog dialog = new JDialog(this, "添加岗位", true);
        dialog.setSize(600, 500);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(8, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField companyField = new JTextField();
        JTextField jobField = new JTextField();
        JTextField salaryField = new JTextField();
        JTextField locationField = new JTextField();
        JTextField dateField = new JTextField(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        String[] statusOptions = {"待投递", "已投递", "待面试", "面试中", "已录用", "已拒绝"};
        JComboBox<String> statusComboBox = new JComboBox<>(statusOptions);
        JTextArea requirementsArea = new JTextArea(5, 20);
        JScrollPane requirementsScrollPane = new JScrollPane(requirementsArea);

        formPanel.add(new JLabel("企业名称 *:"));
        formPanel.add(companyField);
        formPanel.add(new JLabel("岗位名称 *:"));
        formPanel.add(jobField);
        formPanel.add(new JLabel("薪资:"));
        formPanel.add(salaryField);
        formPanel.add(new JLabel("工作地点:"));
        formPanel.add(locationField);
        formPanel.add(new JLabel("发布日期:"));
        formPanel.add(dateField);
        formPanel.add(new JLabel("状态:"));
        formPanel.add(statusComboBox);
        formPanel.add(new JLabel("具体要求:"));
        formPanel.add(requirementsScrollPane);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton saveButton = new JButton("保存");
        JButton cancelButton = new JButton("取消");

        saveButton.addActionListener(e -> {
            if (companyField.getText().trim().isEmpty() || jobField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "企业名称和岗位名称不能为空！", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Job job = new Job();
            job.setCompanyName(companyField.getText());
            job.setJobName(jobField.getText());
            job.setSalary(salaryField.getText());
            job.setRequirements(requirementsArea.getText());
            job.setLocation(locationField.getText());
            job.setPostDate(dateField.getText());
            job.setStatus((String) statusComboBox.getSelectedItem());

            int id = jobController.addJob(job);
            if (id > 0) {
                JOptionPane.showMessageDialog(dialog, "添加成功！");
                dialog.dispose();
                loadJobs();
            } else {
                JOptionPane.showMessageDialog(dialog, "添加失败！", "错误", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void showEditJobDialog(int jobId) {
        Job job = jobController.getJobById(jobId);
        if (job == null) {
            JOptionPane.showMessageDialog(this, "岗位信息不存在！", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JDialog dialog = new JDialog(this, "编辑岗位", true);
        dialog.setSize(600, 500);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(8, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField companyField = new JTextField(job.getCompanyName());
        JTextField jobField = new JTextField(job.getJobName());
        JTextField salaryField = new JTextField(job.getSalary());
        JTextField locationField = new JTextField(job.getLocation());
        JTextField dateField = new JTextField(job.getPostDate());
        String[] statusOptions = {"待投递", "已投递", "待面试", "面试中", "已录用", "已拒绝"};
        JComboBox<String> statusComboBox = new JComboBox<>(statusOptions);
        statusComboBox.setSelectedItem(job.getStatus());
        JTextArea requirementsArea = new JTextArea(job.getRequirements(), 5, 20);
        JScrollPane requirementsScrollPane = new JScrollPane(requirementsArea);

        formPanel.add(new JLabel("企业名称 *:"));
        formPanel.add(companyField);
        formPanel.add(new JLabel("岗位名称 *:"));
        formPanel.add(jobField);
        formPanel.add(new JLabel("薪资:"));
        formPanel.add(salaryField);
        formPanel.add(new JLabel("工作地点:"));
        formPanel.add(locationField);
        formPanel.add(new JLabel("发布日期:"));
        formPanel.add(dateField);
        formPanel.add(new JLabel("状态:"));
        formPanel.add(statusComboBox);
        formPanel.add(new JLabel("具体要求:"));
        formPanel.add(requirementsScrollPane);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton saveButton = new JButton("保存");
        JButton cancelButton = new JButton("取消");

        saveButton.addActionListener(e -> {
            if (companyField.getText().trim().isEmpty() || jobField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "企业名称和岗位名称不能为空！", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }

            job.setCompanyName(companyField.getText());
            job.setJobName(jobField.getText());
            job.setSalary(salaryField.getText());
            job.setRequirements(requirementsArea.getText());
            job.setLocation(locationField.getText());
            job.setPostDate(dateField.getText());
            job.setStatus((String) statusComboBox.getSelectedItem());

            if (jobController.updateJob(job)) {
                JOptionPane.showMessageDialog(dialog, "更新成功！");
                dialog.dispose();
                loadJobs();
            } else {
                JOptionPane.showMessageDialog(dialog, "更新失败！", "错误", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void deleteJob(int jobId) {
        int confirm = JOptionPane.showConfirmDialog(this, "确定要删除这个岗位信息吗？", "确认删除", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (jobController.deleteJob(jobId)) {
                JOptionPane.showMessageDialog(this, "删除成功！");
                loadJobs();
            } else {
                JOptionPane.showMessageDialog(this, "删除失败！", "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // 按钮渲染器
    class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            if (isSelected) {
                setForeground(table.getSelectionForeground());
                setBackground(table.getSelectionBackground());
            } else {
                setForeground(table.getForeground());
                setBackground(UIManager.getColor("Button.background"));
            }
            setText((value == null) ? "" : value.toString());
            return this;
        }
    }

    // 按钮编辑器
    class ButtonEditor extends DefaultCellEditor {
        private JButton button;
        private String label;
        private boolean clicked;
        private int row;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            button = new JButton();
            button.setOpaque(true);
            button.addActionListener(e -> fireEditingStopped());
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            this.row = row;
            if (isSelected) {
                button.setForeground(table.getSelectionForeground());
                button.setBackground(table.getSelectionBackground());
            } else {
                button.setForeground(table.getForeground());
                button.setBackground(table.getBackground());
            }
            label = (value == null) ? "" : value.toString();
            button.setText(label);
            clicked = true;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            if (clicked) {
                int jobId = (int) tableModel.getValueAt(row, 0);
                // 弹出菜单让用户选择编辑或删除
                JPopupMenu popup = new JPopupMenu();
                JMenuItem editItem = new JMenuItem("编辑");
                JMenuItem deleteItem = new JMenuItem("删除");
                
                editItem.addActionListener(e -> {
                    showEditJobDialog(jobId);
                    popup.setVisible(false);
                });
                
                deleteItem.addActionListener(e -> {
                    deleteJob(jobId);
                    popup.setVisible(false);
                });
                
                popup.add(editItem);
                popup.add(deleteItem);
                popup.show(button, button.getWidth() / 2, button.getHeight() / 2);
            }
            clicked = false;
            return label;
        }

        @Override
        public boolean stopCellEditing() {
            clicked = false;
            return super.stopCellEditing();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JobView view = new JobView();
            view.setVisible(true);
        });
    }
}