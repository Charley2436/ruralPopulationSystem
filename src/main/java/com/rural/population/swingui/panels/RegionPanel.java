// RegionPanel.java
package com.rural.population.swingui.panels;

import com.rural.population.entity.Region;
import com.rural.population.service.RegionService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class RegionPanel extends JPanel {
    private RegionService service = new RegionService();
    private JTable table;
    private DefaultTableModel tableModel;
    private JTree regionTree;

    public RegionPanel() {
        initComponents();
        loadData();
        loadTreeData();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 分割面板
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(300);

        // 左侧：树
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBorder(BorderFactory.createTitledBorder("地区树状结构"));

        regionTree = new JTree();
        JScrollPane treeScroll = new JScrollPane(regionTree);
        leftPanel.add(treeScroll, BorderLayout.CENTER);

        // 右侧：表格
        JPanel rightPanel = new JPanel(new BorderLayout());

        // 工具栏
        JPanel toolbarPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));

        JButton addBtn = new JButton("添加");
        JButton editBtn = new JButton("编辑");
        JButton deleteBtn = new JButton("删除");
        JButton refreshBtn = new JButton("刷新");
        JButton showTreeBtn = new JButton("显示树状结构");

        addBtn.addActionListener(this::addRegion);
        editBtn.addActionListener(this::editRegion);
        deleteBtn.addActionListener(this::deleteRegion);
        refreshBtn.addActionListener(e -> {
            loadData();
            loadTreeData();
        });
        showTreeBtn.addActionListener(e -> showTreeInConsole());

        toolbarPanel.add(addBtn);
        toolbarPanel.add(editBtn);
        toolbarPanel.add(deleteBtn);
        toolbarPanel.add(refreshBtn);
        toolbarPanel.add(showTreeBtn);

        rightPanel.add(toolbarPanel, BorderLayout.NORTH);

        // 表格
        String[] columns = {"ID", "编码", "名称", "类型", "父ID", "创建时间"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(25);
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createTitledBorder("地区列表"));

        rightPanel.add(tableScroll, BorderLayout.CENTER);

        splitPane.setLeftComponent(leftPanel);
        splitPane.setRightComponent(rightPanel);

        add(splitPane, BorderLayout.CENTER);
    }

    private void loadData() {
        SwingWorker<List<Region>, Void> worker = new SwingWorker<List<Region>, Void>() {
            @Override
            protected List<Region> doInBackground() throws Exception {
                return service.showAllRegions();
            }

            @Override
            protected void done() {
                try {
                    List<Region> list = get();
                    tableModel.setRowCount(0);

                    for (Region region : list) {
                        tableModel.addRow(new Object[]{
                                region.getId(),
                                region.getRegionCode(),
                                region.getRegionName(),
                                getTypeName(region.getRegionType()),
                                region.getParentId(),
                                region.getCreatedTime()
                        });
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(RegionPanel.this,
                            "加载数据失败: " + e.getMessage(),
                            "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        worker.execute();
    }

    private void loadTreeData() {
        SwingWorker<List<Region>, Void> worker = new SwingWorker<List<Region>, Void>() {
            @Override
            protected List<Region> doInBackground() throws Exception {
                return service.getRegionTreeList();
            }

            @Override
            protected void done() {
                try {
                    List<Region> provinces = get();
                    DefaultMutableTreeNode root = new DefaultMutableTreeNode("中国");

                    for (Region province : provinces) {
                        DefaultMutableTreeNode provinceNode = new DefaultMutableTreeNode(
                                province.getRegionName() + " (" + province.getRegionCode() + ")"
                        );
                        root.add(provinceNode);

                        for (Region city : province.getChildren()) {
                            DefaultMutableTreeNode cityNode = new DefaultMutableTreeNode(
                                    city.getRegionName() + " (" + city.getRegionCode() + ")"
                            );
                            provinceNode.add(cityNode);

                            for (Region county : city.getChildren()) {
                                DefaultMutableTreeNode countyNode = new DefaultMutableTreeNode(
                                        county.getRegionName() + " (" + county.getRegionCode() + ")"
                                );
                                cityNode.add(countyNode);
                            }
                        }
                    }

                    regionTree.setModel(new DefaultTreeModel(root));

                    // 展开所有节点
                    for (int i = 0; i < regionTree.getRowCount(); i++) {
                        regionTree.expandRow(i);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        worker.execute();
    }

    private void addRegion(ActionEvent e) {
        // 调用控制台版本的方法
        new Thread(() -> {
            service.addRegion();
        }).start();

        // 延迟刷新
        new javax.swing.Timer(2000, ev -> {
            loadData();
            loadTreeData();
        }).start();
    }

    private void editRegion(ActionEvent e) {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要编辑的记录", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 调用控制台版本的方法
        new Thread(() -> {
            service.updateRegion();
        }).start();

        // 延迟刷新
        new javax.swing.Timer(2000, ev -> {
            loadData();
            loadTreeData();
        }).start();
    }

    private void deleteRegion(ActionEvent e) {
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
                    if (service.deleteRegion(id)) {
                        SwingUtilities.invokeLater(() -> {
                            JOptionPane.showMessageDialog(this, "删除成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                            loadData();
                            loadTreeData();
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

    private void showTreeInConsole() {
        // 调用控制台版本的方法
        new Thread(() -> {
            service.showRegionTree();
        }).start();
    }

    private String getTypeName(int type) {
        switch (type) {
            case 1: return "省";
            case 2: return "市";
            case 3: return "县";
            case 4: return "乡";
            case 5: return "村";
            default: return "未知";
        }
    }
}