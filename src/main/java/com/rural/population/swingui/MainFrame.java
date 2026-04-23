// MainFrame.java - 主窗口
package com.rural.population.swingui;

import com.rural.population.swingui.dialogs.LoginDialog;
import com.rural.population.entity.Operator;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private Operator currentUser;
    private JLabel statusLabel;
    private JTabbedPane tabbedPane;

    public MainFrame() {
        initComponents();
        showLoginDialog();
    }

    private void initComponents() {
        setTitle("农村人口统计系统");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null); // 居中显示

        // 创建菜单栏
        createMenuBar();

        // 创建工具栏
        createToolBar();

        // 创建主内容面板
        createMainPanel();

        // 创建状态栏
        createStatusBar();
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // 文件菜单
        JMenu fileMenu = new JMenu("文件");
        JMenuItem logoutItem = new JMenuItem("退出登录");
        JMenuItem exitItem = new JMenuItem("退出系统");

        logoutItem.addActionListener(e -> logout());
        exitItem.addActionListener(e -> exitSystem());

        fileMenu.add(logoutItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        // 查看菜单
        JMenu viewMenu = new JMenu("查看");
        JMenuItem refreshItem = new JMenuItem("刷新");
        JMenuItem zoomInItem = new JMenuItem("放大");
        JMenuItem zoomOutItem = new JMenuItem("缩小");

        viewMenu.add(refreshItem);
        viewMenu.addSeparator();
        viewMenu.add(zoomInItem);
        viewMenu.add(zoomOutItem);

        // 帮助菜单
        JMenu helpMenu = new JMenu("帮助");
        JMenuItem aboutItem = new JMenuItem("关于");
        JMenuItem helpItem = new JMenuItem("使用帮助");

        aboutItem.addActionListener(e -> showAboutDialog());
        helpItem.addActionListener(e -> showHelpDialog());

        helpMenu.add(helpItem);
        helpMenu.addSeparator();
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(viewMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private void createToolBar() {
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);

        // 添加工具按钮
        JButton addButton = new JButton(new ImageIcon("icons/add.png"));
        addButton.setToolTipText("添加");
        JButton editButton = new JButton(new ImageIcon("icons/edit.png"));
        editButton.setToolTipText("编辑");
        JButton deleteButton = new JButton(new ImageIcon("icons/delete.png"));
        deleteButton.setToolTipText("删除");
        JButton refreshButton = new JButton(new ImageIcon("icons/refresh.png"));
        refreshButton.setToolTipText("刷新");
        JButton printButton = new JButton(new ImageIcon("icons/print.png"));
        printButton.setToolTipText("打印");
        JButton exportButton = new JButton(new ImageIcon("icons/export.png"));
        exportButton.setToolTipText("导出");

        toolBar.add(addButton);
        toolBar.add(editButton);
        toolBar.add(deleteButton);
        toolBar.addSeparator();
        toolBar.add(refreshButton);
        toolBar.addSeparator();
        toolBar.add(printButton);
        toolBar.add(exportButton);

        add(toolBar, BorderLayout.NORTH);
    }

    private void createMainPanel() {
        tabbedPane = new JTabbedPane();

        // 这里暂时不添加具体的面板，等登录后根据用户权限添加

        add(tabbedPane, BorderLayout.CENTER);
    }

    private void createStatusBar() {
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBorder(BorderFactory.createEtchedBorder());

        statusLabel = new JLabel("就绪");
        statusPanel.add(statusLabel, BorderLayout.WEST);

        // 添加用户信息
        JLabel userLabel = new JLabel("未登录");
        statusPanel.add(userLabel, BorderLayout.EAST);

        add(statusPanel, BorderLayout.SOUTH);
    }

    private void showLoginDialog() {
        LoginDialog loginDialog = new LoginDialog(this, true);
        loginDialog.setVisible(true);

        if (loginDialog.isLoginSuccessful()) {
            currentUser = loginDialog.getLoggedInUser();
            updateUIAfterLogin();
        } else {
            // 用户取消登录，退出程序
            System.exit(0);
        }
    }

    private void updateUIAfterLogin() {
        setTitle("农村人口统计系统 - 当前用户: " + currentUser.getName());

        // 根据用户权限添加功能模块
        if (currentUser.isAdmin()) {
            addAdminModules();
        } else {
            addOperatorModules();
        }

        // 更新状态栏
        updateStatusBar();

        // 重新布局
        revalidate();
        repaint();
    }

    private void addAdminModules() {
        tabbedPane.addTab("贫困种类管理", new com.rural.population.swingui.panels.PovertyTypePanel());
        tabbedPane.addTab("地区管理", new com.rural.population.swingui.panels.RegionPanel());
        tabbedPane.addTab("操作员管理", new com.rural.population.swingui.panels.OperatorPanel());
        tabbedPane.addTab("户头管理", new com.rural.population.swingui.panels.HouseholdPanel());
        tabbedPane.addTab("家庭成员管理", new com.rural.population.swingui.panels.FamilyMemberPanel());
        tabbedPane.addTab("系统统计", createStatisticsPanel());
    }

    private void addOperatorModules() {
        com.rural.population.swingui.panels.HouseholdPanel householdPanel = new com.rural.population.swingui.panels.HouseholdPanel();
        householdPanel.setCurrentOperatorId(currentUser.getId());
        tabbedPane.addTab("户头管理", householdPanel);
        tabbedPane.addTab("家庭成员管理", new com.rural.population.swingui.panels.FamilyMemberPanel());
        tabbedPane.addTab("我的统计", createMyStatisticsPanel());
    }

    private JPanel createStatisticsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("系统统计功能开发中...", SwingConstants.CENTER);
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createMyStatisticsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("我的统计功能开发中...", SwingConstants.CENTER);
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }

    private void updateStatusBar() {
        String status = "当前用户: " + currentUser.getName() +
                " (" + (currentUser.isAdmin() ? "管理员" : "操作员") + ")";
        statusLabel.setText(status);
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "确定要退出登录吗？",
                "退出登录",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            // 清空当前用户
            currentUser = null;

            // 移除所有选项卡
            tabbedPane.removeAll();

            // 显示登录对话框
            showLoginDialog();
        }
    }

    private void exitSystem() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "确定要退出系统吗？",
                "退出系统",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    private void showAboutDialog() {
        JOptionPane.showMessageDialog(
                this,
                "农村人口统计系统 v1.0\n\n" +
                        "开发团队: 课程设计项目组\n" +
                        "开发时间: 2024年\n" +
                        "技术支持: Java Swing + MySQL",
                "关于",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void showHelpDialog() {
        JOptionPane.showMessageDialog(
                this,
                "系统使用帮助:\n\n" +
                        "1. 使用Tab键在不同控件间切换\n" +
                        "2. 双击表格行可查看详情\n" +
                        "3. 右键表格有更多操作选项\n" +
                        "4. 支持数据导出和打印\n\n" +
                        "如有问题请联系管理员。",
                "使用帮助",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // 获取当前登录用户
    public Operator getCurrentUser() {
        return currentUser;
    }

    // 显示消息的方法
    public void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }

    // 显示确认对话框
    public boolean showConfirm(String message, String title) {
        int result = JOptionPane.showConfirmDialog(
                this,
                message,
                title,
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        return result == JOptionPane.YES_OPTION;
    }
}