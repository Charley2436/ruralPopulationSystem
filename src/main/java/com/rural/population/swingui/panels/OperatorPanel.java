// OperatorPanel.java
package com.rural.population.swingui.panels;

import com.rural.population.entity.Operator;
import com.rural.population.service.OperatorService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class OperatorPanel extends JPanel {
    private OperatorService service = new OperatorService();
    private JTable table;
    private DefaultTableModel tableModel;

    public OperatorPanel() {
        initComponents();
        loadData();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 工具栏
        JPanel toolbarPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));

        JButton addBtn = new JButton("添加");
        JButton editBtn = new JButton("编辑");
        JButton deleteBtn = new JButton("删除");
        JButton refreshBtn = new JButton("刷新");
        JButton showAllBtn = new JButton("显示全部");
        JButton changePwdBtn = new JButton("修改密码");

        addBtn.addActionListener(this::addOperator);
        editBtn.addActionListener(this::editOperator);
        deleteBtn.addActionListener(this::deleteOperator);
        refreshBtn.addActionListener(e -> loadData());
        showAllBtn.addActionListener(e -> showAllInConsole());
        changePwdBtn.addActionListener(this::changePassword);

        toolbarPanel.add(addBtn);
        toolbarPanel.add(editBtn);
        toolbarPanel.add(deleteBtn);
        toolbarPanel.add(refreshBtn);
        toolbarPanel.add(showAllBtn);
        toolbarPanel.add(changePwdBtn);

        add(toolbarPanel, BorderLayout.NORTH);

        // 表格
        String[] columns = {"ID", "用户名", "姓名", "性别", "手机号", "地区", "管理员"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("操作员列表"));

        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadData() {
        SwingWorker<List<Operator>, Void> worker = new SwingWorker<List<Operator>, Void>() {
            @Override
            protected List<Operator> doInBackground() throws Exception {
                return service.getAllOperators();
            }

            @Override
            protected void done() {
                try {
                    List<Operator> list = get();
                    tableModel.setRowCount(0);

                    for (Operator op : list) {
                        tableModel.addRow(new Object[]{
                                op.getId(),
                                op.getUsername(),
                                op.getName(),
                                op.getGender(),
                                op.getPhone(),
                                op.getWorkRegionName() != null ? op.getWorkRegionName() : "未分配",
                                op.isAdmin() ? "是" : "否"
                        });
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(OperatorPanel.this,
                            "加载数据失败: " + e.getMessage(),
                            "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        worker.execute();
    }

    private void addOperator(ActionEvent e) {
        // 调用控制台版本的方法
        new Thread(() -> {
            service.addOperator();
        }).start();

        // 延迟刷新
        new javax.swing.Timer(2000, ev -> loadData()).start();
    }

    private void editOperator(ActionEvent e) {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要编辑的记录", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 调用控制台版本的方法
        new Thread(() -> {
            service.updateOperator();
        }).start();

        // 延迟刷新
        new javax.swing.Timer(2000, ev -> loadData()).start();
    }

    private void deleteOperator(ActionEvent e) {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要删除的记录", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        String name = (String) tableModel.getValueAt(row, 2);

        int confirm = JOptionPane.showConfirmDialog(this,
                "确定要删除 '" + name + "' 吗？",
                "确认删除", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            new Thread(() -> {
                try {
                    if (service.deleteOperator(id)) {
                        SwingUtilities.invokeLater(() -> {
                            JOptionPane.showMessageDialog(this, "删除成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                            loadData();
                        });
                    }
                } catch (Exception ex) {
                    SwingUtilities.invokeLater(() -> {
                        JOptionPane.showMessageDialog(this, "删除失败: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
                    });
                }
            }).start();
        }
    }

    private void showAllInConsole() {
        // 调用控制台版本的方法
        new Thread(() -> {
            service.showAllOperators();
        }).start();
    }

    private void changePassword(ActionEvent e) {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请先选择操作员", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        String name = (String) tableModel.getValueAt(row, 2);

        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "修改密码 - " + name, true);
        dialog.setSize(300, 200);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("新密码:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        JPasswordField pwdField = new JPasswordField(15);
        panel.add(pwdField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        gbc.weightx = 0;
        panel.add(new JLabel("确认密码:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        JPasswordField confirmField = new JPasswordField(15);
        panel.add(confirmField, gbc);

        // 按钮
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        JButton saveBtn = new JButton("保存");
        JButton cancelBtn = new JButton("取消");

        saveBtn.addActionListener(ev -> {
            String newPwd = new String(pwdField.getPassword());
            String confirmPwd = new String(confirmField.getPassword());

            if (!newPwd.equals(confirmPwd)) {
                JOptionPane.showMessageDialog(dialog, "两次密码不一致", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 这里需要调用修改密码的方法
            // service.changePassword(id, newPwd);
            JOptionPane.showMessageDialog(dialog, "密码修改功能开发中", "提示", JOptionPane.INFORMATION_MESSAGE);
            dialog.dispose();
        });

        cancelBtn.addActionListener(ev -> dialog.dispose());

        btnPanel.add(saveBtn);
        btnPanel.add(cancelBtn);
        panel.add(btnPanel, gbc);

        dialog.add(panel);
        dialog.setVisible(true);
    }
}