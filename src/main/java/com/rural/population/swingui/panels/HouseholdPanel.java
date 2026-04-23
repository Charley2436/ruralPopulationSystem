// HouseholdPanel.java
package com.rural.population.swingui.panels;

import com.rural.population.entity.Household;
import com.rural.population.service.HouseholdService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class HouseholdPanel extends JPanel {
    private HouseholdService service = new HouseholdService();
    private JTable table;
    private DefaultTableModel tableModel;

    public HouseholdPanel() {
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
        JButton detailsBtn = new JButton("查看详情");
        JButton searchBtn = new JButton("搜索");
        JButton statsBtn = new JButton("统计");

        addBtn.addActionListener(this::addHousehold);
        editBtn.addActionListener(this::editHousehold);
        deleteBtn.addActionListener(this::deleteHousehold);
        refreshBtn.addActionListener(e -> loadData());
        showAllBtn.addActionListener(e -> showAllInConsole());
        detailsBtn.addActionListener(this::showDetails);
        searchBtn.addActionListener(this::searchHouseholds);
        statsBtn.addActionListener(e -> showStatistics());

        toolbarPanel.add(addBtn);
        toolbarPanel.add(editBtn);
        toolbarPanel.add(deleteBtn);
        toolbarPanel.add(refreshBtn);
        toolbarPanel.add(showAllBtn);
        toolbarPanel.add(detailsBtn);
        toolbarPanel.add(searchBtn);
        toolbarPanel.add(statsBtn);

        add(toolbarPanel, BorderLayout.NORTH);

        // 表格
        String[] columns = {"ID", "户主姓名", "身份证号", "性别", "家庭人口", "联系电话", "贫困类型", "地区"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("户头列表"));

        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadData() {
        SwingWorker<List<Household>, Void> worker = new SwingWorker<List<Household>, Void>() {
            @Override
            protected List<Household> doInBackground() throws Exception {
                return service.getAllHouseholds();
            }

            @Override
            protected void done() {
                try {
                    List<Household> list = get();
                    tableModel.setRowCount(0);

                    for (Household h : list) {
                        tableModel.addRow(new Object[]{
                                h.getId(),
                                h.getHouseholderName(),
                                formatIdCard(h.getIdCard()),
                                h.getGender(),
                                h.getFamilySize(),
                                h.getPhone(),
                                h.getPovertyTypeName() != null ? h.getPovertyTypeName() : "未知",
                                h.getRegionName() != null ? h.getRegionName() : "未知"
                        });
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(HouseholdPanel.this,
                            "加载数据失败: " + e.getMessage(),
                            "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        worker.execute();
    }

    private void addHousehold(ActionEvent e) {
        // 调用控制台版本的方法
        new Thread(() -> {
            service.addHousehold(1); // 假设当前操作员ID为1
        }).start();

        // 延迟刷新
        new javax.swing.Timer(2000, ev -> loadData()).start();
    }

    private void editHousehold(ActionEvent e) {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要编辑的记录", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 调用控制台版本的方法
        new Thread(() -> {
            service.updateHousehold();
        }).start();

        // 延迟刷新
        new javax.swing.Timer(2000, ev -> loadData()).start();
    }

    private void deleteHousehold(ActionEvent e) {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要删除的记录", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        String name = (String) tableModel.getValueAt(row, 1);

        int confirm = JOptionPane.showConfirmDialog(this,
                "确定要删除户头 '" + name + "' 吗？\n注意：将同时删除所有家庭成员！",
                "确认删除", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            new Thread(() -> {
                try {
                    if (service.deleteHousehold(id)) {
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
            service.showAllHouseholds();
        }).start();
    }

    private void showDetails(ActionEvent e) {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要查看的记录", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);

        // 调用控制台版本的方法
        new Thread(() -> {
            service.showHouseholdDetails();
        }).start();
    }

    private void searchHouseholds(ActionEvent e) {
        String keyword = JOptionPane.showInputDialog(this, "请输入搜索关键词（户主姓名或身份证号）:");
        if (keyword != null && !keyword.trim().isEmpty()) {
            // 调用控制台版本的方法
            new Thread(() -> {
                service.searchHouseholds();
            }).start();
        }
    }

    private void showStatistics() {
        // 调用控制台版本的方法
        new Thread(() -> {
            service.showStatistics();
        }).start();
    }

    private String formatIdCard(String idCard) {
        if (idCard == null || idCard.length() <= 10) return idCard;
        return idCard.substring(0, 6) + "..." + idCard.substring(idCard.length() - 4);
    }

    public void setCurrentOperatorId(Integer id) {
    }
}