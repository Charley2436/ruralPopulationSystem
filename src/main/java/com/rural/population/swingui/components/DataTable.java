// DataTable.java - 自定义数据表格组件
package com.rural.population.swingui.components;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class DataTable extends JTable {
    public DataTable(Object[][] data, Object[] columnNames) {
        super(data, columnNames);
        initComponents();
    }

    public DataTable(DefaultTableModel model) {
        super(model);
        initComponents();
    }

    private void initComponents() {
        // 设置表格外观
        setRowHeight(28);
        setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        setGridColor(new Color(220, 220, 220));
        setShowGrid(true);
        setShowHorizontalLines(true);
        setShowVerticalLines(true);

        // 设置表头
        JTableHeader header = getTableHeader();
        header.setFont(new Font("微软雅黑", Font.BOLD, 13));
        header.setBackground(new Color(52, 73, 94));
        header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);

        // 设置单元格渲染器
        setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value,
                        isSelected, hasFocus, row, column);

                // 设置交替行颜色
                if (!isSelected) {
                    if (row % 2 == 0) {
                        c.setBackground(new Color(240, 240, 240));
                    } else {
                        c.setBackground(Color.WHITE);
                    }
                }

                // 设置字体
                c.setFont(new Font("微软雅黑", Font.PLAIN, 12));

                // 居中对齐（除了某些列）
                if (column != 2) { // 假设第二列是描述，左对齐
                    ((JLabel) c).setHorizontalAlignment(SwingConstants.CENTER);
                }

                return c;
            }
        });

        // 设置选择渲染器
        setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value,
                        isSelected, hasFocus, row, column);

                // 选中行的样式
                if (isSelected) {
                    c.setBackground(new Color(52, 152, 219));
                    c.setForeground(Color.WHITE);
                }

                return c;
            }
        });

        // 启用排序
        setAutoCreateRowSorter(true);

        // 设置列宽自适应
        setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
    }

    // 添加行选择监听器
    public void addRowSelectionListener(Runnable onSelectionChanged) {
        getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                onSelectionChanged.run();
            }
        });
    }

    // 获取选中行的数据
    public Object getSelectedValue(int column) {
        int row = getSelectedRow();
        if (row >= 0) {
            int modelRow = convertRowIndexToModel(row);
            return getModel().getValueAt(modelRow, column);
        }
        return null;
    }

    // 获取选中行的ID（假设第一列是ID）
    public Integer getSelectedId() {
        Object value = getSelectedValue(0);
        return value != null ? (Integer) value : null;
    }
}