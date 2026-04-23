package com.rural.population.swingui.panels;

import com.rural.population.entity.FamilyMember;
import com.rural.population.service.FamilyMemberService;
import com.rural.population.service.HouseholdService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.List;

public class FamilyMemberPanel extends JPanel {
    private FamilyMemberService familyMemberService = new FamilyMemberService();
    private HouseholdService householdService = new HouseholdService();
    private JTable table;
    private DefaultTableModel tableModel;

    public FamilyMemberPanel() {
        initComponents();
        loadData();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 工具栏
        JPanel toolbarPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));

        JButton addButton = new JButton("添加");
        JButton editButton = new JButton("编辑");
        JButton deleteButton = new JButton("删除");
        JButton refreshButton = new JButton("刷新");
        JButton showAllButton = new JButton("显示全部");
        JButton searchButton = new JButton("搜索");
        JButton byHouseholdButton = new JButton("按户头查看");
        JButton statsButton = new JButton("统计");

        toolbarPanel.add(addButton);
        toolbarPanel.add(editButton);
        toolbarPanel.add(deleteButton);
        toolbarPanel.add(refreshButton);
        toolbarPanel.add(showAllButton);
        toolbarPanel.add(searchButton);
        toolbarPanel.add(byHouseholdButton);
        toolbarPanel.add(statsButton);

        add(toolbarPanel, BorderLayout.NORTH);

        // 表格
        String[] columns = {"ID", "姓名", "身份证号", "性别", "与户主关系", "联系电话", "工作单位", "所属户头"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("家庭成员列表"));

        add(scrollPane, BorderLayout.CENTER);

        // 事件监听
        addButton.addActionListener(e -> addFamilyMember());
        editButton.addActionListener(e -> editFamilyMember());
        deleteButton.addActionListener(e -> deleteFamilyMember());
        refreshButton.addActionListener(e -> loadData());
        showAllButton.addActionListener(e -> showAllFamilyMembers());
        searchButton.addActionListener(e -> searchFamilyMembers());
        byHouseholdButton.addActionListener(e -> showByHousehold());
        statsButton.addActionListener(e -> showStatistics());

        // 双击查看详情
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    try {
                        showFamilyMemberDetails();
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(FamilyMemberPanel.this,
                                "查看详情失败: " + ex.getMessage(),
                                "错误", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
    }

    private void loadData() {
        SwingWorker<List<FamilyMember>, Void> worker = new SwingWorker<List<FamilyMember>, Void>() {
            @Override
            protected List<FamilyMember> doInBackground() throws Exception {
                return familyMemberService.getAllFamilyMembers();
            }

            @Override
            protected void done() {
                try {
                    List<FamilyMember> list = get();
                    tableModel.setRowCount(0);

                    for (FamilyMember fm : list) {
                        Object[] row = {
                                fm.getId(),
                                fm.getName(),
                                formatIdCard(fm.getIdCard()),
                                fm.getGender(),
                                fm.getRelationToHouseholder(),
                                fm.getPhone() != null ? fm.getPhone() : "无",
                                fm.getWorkUnit() != null ? fm.getWorkUnit() : "无",
                                fm.getHouseholderName() != null ? fm.getHouseholderName() : "未知"
                        };
                        tableModel.addRow(row);
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(FamilyMemberPanel.this,
                            "加载数据失败: " + e.getMessage(),
                            "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        worker.execute();
    }

    private void addFamilyMember() {
        JDialog dialog = new JDialog((Frame)SwingUtilities.getWindowAncestor(this), "添加家庭成员", true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 户头ID
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("户头ID:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        JTextField householdIdField = new JTextField(20);
        panel.add(householdIdField, gbc);

        // 姓名
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.weightx = 0;
        panel.add(new JLabel("姓名:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        JTextField nameField = new JTextField(20);
        panel.add(nameField, gbc);

        // 身份证号
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.weightx = 0;
        panel.add(new JLabel("身份证号:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        JTextField idCardField = new JTextField(20);
        panel.add(idCardField, gbc);

        // 性别
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.weightx = 0;
        panel.add(new JLabel("性别:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        JComboBox<String> genderCombo = new JComboBox<>(new String[]{"男", "女"});
        panel.add(genderCombo, gbc);

        // 与户主关系
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.weightx = 0;
        panel.add(new JLabel("与户主关系:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        JTextField relationField = new JTextField(20);
        panel.add(relationField, gbc);

        // 按钮
        gbc.gridx = 0; gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        JButton saveButton = new JButton("保存");
        JButton cancelButton = new JButton("取消");

        saveButton.addActionListener(e -> {
            String householdIdStr = householdIdField.getText().trim();
            String name = nameField.getText().trim();
            String idCard = idCardField.getText().trim();
            String gender = (String) genderCombo.getSelectedItem();
            String relation = relationField.getText().trim();

            if (householdIdStr.isEmpty() || name.isEmpty() || idCard.isEmpty() || relation.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "所有字段都不能为空", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                int householdId = Integer.parseInt(householdIdStr);
                FamilyMember member = new FamilyMember(householdId, name, idCard, gender, relation);

                // 调用Service方法添加家庭成员
                // 这里需要实现对应的Service方法
                JOptionPane.showMessageDialog(dialog, "添加家庭成员功能开发中", "提示", JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
                loadData();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "户头ID必须是数字", "错误", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        panel.add(buttonPanel, gbc);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void editFamilyMember() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要编辑的记录", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        JOptionPane.showMessageDialog(this,
                "编辑家庭成员 ID: " + id + "\n" +
                        "需要实现编辑表单",
                "功能提示", JOptionPane.INFORMATION_MESSAGE);
    }

    private void deleteFamilyMember() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要删除的记录", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        String name = (String) tableModel.getValueAt(row, 1);

        int confirm = JOptionPane.showConfirmDialog(this,
                "确定要删除家庭成员 '" + name + "' 吗？",
                "确认删除", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (familyMemberService.deleteFamilyMember(id)) {
                    JOptionPane.showMessageDialog(this, "删除成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                    loadData();
                } else {
                    JOptionPane.showMessageDialog(this, "删除失败", "错误", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "删除失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showAllFamilyMembers() {
        // 调用控制台版本的方法
        new Thread(() -> {
            familyMemberService.showAllFamilyMembers();
        }).start();
    }

    private void searchFamilyMembers() {
        String keyword = JOptionPane.showInputDialog(this, "请输入搜索关键词（姓名或身份证号）:");
        if (keyword != null && !keyword.trim().isEmpty()) {
            SwingWorker<List<FamilyMember>, Void> worker = new SwingWorker<List<FamilyMember>, Void>() {
                @Override
                protected List<FamilyMember> doInBackground() throws Exception {
                    return familyMemberService.searchFamilyMembers(keyword);
                }

                @Override
                protected void done() {
                    try {
                        List<FamilyMember> list = get();
                        tableModel.setRowCount(0);

                        for (FamilyMember fm : list) {
                            Object[] row = {
                                    fm.getId(),
                                    fm.getName(),
                                    formatIdCard(fm.getIdCard()),
                                    fm.getGender(),
                                    fm.getRelationToHouseholder(),
                                    fm.getPhone() != null ? fm.getPhone() : "无",
                                    fm.getWorkUnit() != null ? fm.getWorkUnit() : "无",
                                    fm.getHouseholderName() != null ? fm.getHouseholderName() : "未知"
                            };
                            tableModel.addRow(row);
                        }

                        JOptionPane.showMessageDialog(FamilyMemberPanel.this,
                                "找到 " + list.size() + " 条记录",
                                "搜索结果", JOptionPane.INFORMATION_MESSAGE);

                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(FamilyMemberPanel.this,
                                "搜索失败: " + e.getMessage(),
                                "错误", JOptionPane.ERROR_MESSAGE);
                    }
                }
            };
            worker.execute();
        }
    }

    private void showByHousehold() {
        String householdIdStr = JOptionPane.showInputDialog(this, "请输入户头ID:");
        if (householdIdStr != null && !householdIdStr.trim().isEmpty()) {
            try {
                int householdId = Integer.parseInt(householdIdStr);
                SwingWorker<List<FamilyMember>, Void> worker = new SwingWorker<List<FamilyMember>, Void>() {
                    @Override
                    protected List<FamilyMember> doInBackground() throws Exception {
                        return familyMemberService.getFamilyMembersByHouseholdId(householdId);
                    }

                    @Override
                    protected void done() {
                        try {
                            List<FamilyMember> list = get();
                            tableModel.setRowCount(0);

                            for (FamilyMember fm : list) {
                                Object[] row = {
                                        fm.getId(),
                                        fm.getName(),
                                        formatIdCard(fm.getIdCard()),
                                        fm.getGender(),
                                        fm.getRelationToHouseholder(),
                                        fm.getPhone() != null ? fm.getPhone() : "无",
                                        fm.getWorkUnit() != null ? fm.getWorkUnit() : "无",
                                        fm.getHouseholderName() != null ? fm.getHouseholderName() : "未知"
                                };
                                tableModel.addRow(row);
                            }

                            JOptionPane.showMessageDialog(FamilyMemberPanel.this,
                                    "该户头共有 " + list.size() + " 个家庭成员",
                                    "查询结果", JOptionPane.INFORMATION_MESSAGE);

                        } catch (Exception e) {
                            JOptionPane.showMessageDialog(FamilyMemberPanel.this,
                                    "查询失败: " + e.getMessage(),
                                    "错误", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                };
                worker.execute();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "户头ID必须是数字", "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showStatistics() {
        // 调用控制台版本的方法
        new Thread(() -> {
            familyMemberService.showStatistics();
        }).start();
    }

    private void showFamilyMemberDetails() throws SQLException {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要查看的记录", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        FamilyMember member = familyMemberService.getFamilyMemberById(id);

        if (member == null) {
            JOptionPane.showMessageDialog(this, "找不到该记录", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JDialog dialog = new JDialog((Frame)SwingUtilities.getWindowAncestor(this), "家庭成员详情", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);

        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("宋体", Font.PLAIN, 14));

        StringBuilder sb = new StringBuilder();
        sb.append("========== 家庭成员详细信息 ==========\n");
        sb.append("成员ID: ").append(member.getId()).append("\n");
        sb.append("所属户头: ").append(member.getHouseholderName() != null ? member.getHouseholderName() : "未知").append("\n");
        sb.append("姓名: ").append(member.getName()).append("\n");
        sb.append("身份证号: ").append(member.getIdCard()).append("\n");
        sb.append("性别: ").append(member.getGender()).append("\n");
        sb.append("与户主关系: ").append(member.getRelationToHouseholder()).append("\n");
        sb.append("家庭住址: ").append(member.getAddress() != null ? member.getAddress() : "无").append("\n");
        sb.append("联系电话: ").append(member.getPhone() != null ? member.getPhone() : "无").append("\n");
        sb.append("工作单位: ").append(member.getWorkUnit() != null ? member.getWorkUnit() : "无").append("\n");
        sb.append("创建时间: ").append(member.getCreatedTime()).append("\n");
        sb.append("=====================================");

        textArea.setText(sb.toString());

        JScrollPane scrollPane = new JScrollPane(textArea);
        dialog.add(scrollPane);
        dialog.setVisible(true);
    }

    private String formatIdCard(String idCard) {
        if (idCard == null || idCard.length() <= 10) {
            return idCard;
        }
        return idCard.substring(0, 6) + "..." + idCard.substring(idCard.length() - 4);
    }
}