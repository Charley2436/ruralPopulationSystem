// PovertyTypePanel.java
package com.rural.population.swingui.panels;

import com.rural.population.entity.PovertyType;
import com.rural.population.service.PovertyTypeService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class PovertyTypePanel extends JPanel {
    private PovertyTypeService service = new PovertyTypeService();
    private JTable table;
    private DefaultTableModel tableModel;

    public PovertyTypePanel() {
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

        addBtn.addActionListener(this::addPovertyType);
        editBtn.addActionListener(this::editPovertyType);
        deleteBtn.addActionListener(this::deletePovertyType);
        refreshBtn.addActionListener(e -> loadData());
        showAllBtn.addActionListener(e -> showAllInConsole());

        toolbarPanel.add(addBtn);
        toolbarPanel.add(editBtn);
        toolbarPanel.add(deleteBtn);
        toolbarPanel.add(refreshBtn);
        toolbarPanel.add(showAllBtn);

        add(toolbarPanel, BorderLayout.NORTH);

        // 表格
        String[] columns = {"ID", "名称", "描述", "创建时间"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("贫困种类列表"));

        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadData() {
        SwingWorker<List<PovertyType>, Void> worker = new SwingWorker<List<PovertyType>, Void>() {
            @Override
            protected List<PovertyType> doInBackground() throws Exception {
                // 调用Service的方法（保持方法名一致）
                return service.showAllPovertyTypes();
            }

            @Override
            protected void done() {
                try {
                    List<PovertyType> list = get();
                    tableModel.setRowCount(0);

                    for (PovertyType pt : list) {
                        tableModel.addRow(new Object[]{
                                pt.getId(),
                                pt.getTypeName(),
                                pt.getDescription(),
                                pt.getCreatedTime()
                        });
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(PovertyTypePanel.this,
                            "加载数据失败: " + e.getMessage(),
                            "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        worker.execute();
    }

    private void addPovertyType(ActionEvent e) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "添加贫困种类", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("名称:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        JTextField nameField = new JTextField(20);
        panel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        gbc.weightx = 0;
        panel.add(new JLabel("描述:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        JTextArea descArea = new JTextArea(3, 20);
        panel.add(new JScrollPane(descArea), gbc);

        // 按钮
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        JButton saveBtn = new JButton("保存");
        JButton cancelBtn = new JButton("取消");

        saveBtn.addActionListener(ev -> {
            String name = nameField.getText().trim();
            String desc = descArea.getText().trim();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "名称不能为空", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 调用控制台版本的方法（需要先获取输入，然后调用service）
            new Thread(() -> {
                service.addPovertyType();
            }).start();

            dialog.dispose();
            loadData();
        });

        cancelBtn.addActionListener(ev -> dialog.dispose());

        btnPanel.add(saveBtn);
        btnPanel.add(cancelBtn);
        panel.add(btnPanel, gbc);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void editPovertyType(ActionEvent e) {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要编辑的记录", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 调用控制台版本的方法
        new Thread(() -> {
            service.updatePovertyType();
        }).start();

        // 刷新数据
        new javax.swing.Timer(1000, ev -> loadData()).start();
    }

    private void deletePovertyType(ActionEvent e) {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要删除的记录", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        String name = (String) tableModel.getValueAt(row, 1);

        int confirm = JOptionPane.showConfirmDialog(this,
                "确定要删除 '" + name + "' 吗？",
                "确认删除", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            // 调用控制台版本的方法（需要在service中实现删除逻辑）
            new Thread(() -> {
                try {
                    if (service.deletePovertyType(id)) {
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
            service.showAllPovertyTypes();
        }).start();
    }
}