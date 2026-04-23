// LoginDialog.java - 登录对话框
package com.rural.population.swingui.dialogs;

import com.rural.population.entity.Operator;
import com.rural.population.service.OperatorService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyAdapter;

public class LoginDialog extends JDialog {
    private OperatorService operatorService;
    private Operator loggedInUser;
    private boolean loginSuccessful = false;

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton cancelButton;

    public LoginDialog(Frame parent, boolean modal) {
        super(parent, modal);
        operatorService = new OperatorService();
        initComponents();
    }

    private void initComponents() {
        setTitle("用户登录 - 农村人口统计系统");
        setSize(400, 300);
        setLocationRelativeTo(getParent());
        setResizable(false);
        setLayout(new BorderLayout());

        // 创建顶部图标区域
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(70, 130, 180));
        topPanel.setPreferredSize(new Dimension(400, 80));

        JLabel titleLabel = new JLabel("农村人口统计系统");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));
        topPanel.add(titleLabel);

        add(topPanel, BorderLayout.NORTH);

        // 创建中间表单区域
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 用户名标签
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel usernameLabel = new JLabel("用户名:");
        usernameLabel.setFont(new Font("宋体", Font.PLAIN, 14));
        formPanel.add(usernameLabel, gbc);

        // 用户名输入框
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        usernameField = new JTextField(15);
        usernameField.setFont(new Font("宋体", Font.PLAIN, 14));
        formPanel.add(usernameField, gbc);

        // 密码标签
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        JLabel passwordLabel = new JLabel("密码:");
        passwordLabel.setFont(new Font("宋体", Font.PLAIN, 14));
        formPanel.add(passwordLabel, gbc);

        // 密码输入框
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        passwordField = new JPasswordField(15);
        passwordField.setFont(new Font("宋体", Font.PLAIN, 14));
        formPanel.add(passwordField, gbc);

        // 记住密码复选框
        gbc.gridx = 1;
        gbc.gridy = 2;
        JCheckBox rememberCheckBox = new JCheckBox("记住密码");
        rememberCheckBox.setFont(new Font("宋体", Font.PLAIN, 12));
        formPanel.add(rememberCheckBox, gbc);

        add(formPanel, BorderLayout.CENTER);

        // 创建底部按钮区域
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));

        loginButton = new JButton("登录");
        loginButton.setFont(new Font("宋体", Font.BOLD, 14));
        loginButton.setBackground(new Color(70, 130, 180));
        loginButton.setForeground(Color.WHITE);
        loginButton.setPreferredSize(new Dimension(100, 35));

        cancelButton = new JButton("取消");
        cancelButton.setFont(new Font("宋体", Font.PLAIN, 14));
        cancelButton.setPreferredSize(new Dimension(100, 35));

        buttonPanel.add(loginButton);
        buttonPanel.add(cancelButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // 设置按钮事件
        setupEventListeners();

        // 设置默认按钮（按Enter键触发）
        getRootPane().setDefaultButton(loginButton);
    }

    private void setupEventListeners() {
        // 登录按钮事件
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performLogin();
            }
        });

        // 取消按钮事件
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        // 用户名框按Enter键跳转到密码框
        usernameField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    passwordField.requestFocus();
                }
            }
        });

        // 密码框按Enter键触发登录
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    performLogin();
                }
            }
        });
    }

    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        // 验证输入
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "请输入用户名！",
                    "输入错误",
                    JOptionPane.WARNING_MESSAGE
            );
            usernameField.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "请输入密码！",
                    "输入错误",
                    JOptionPane.WARNING_MESSAGE
            );
            passwordField.requestFocus();
            return;
        }

        // 显示加载中状态
        loginButton.setEnabled(false);
        loginButton.setText("登录中...");

        // 在后台线程中执行登录验证
        SwingWorker<Operator, Void> worker = new SwingWorker<Operator, Void>() {
            @Override
            protected Operator doInBackground() throws Exception {
                // 模拟网络延迟
                Thread.sleep(500);
                return operatorService.validateLogin(username, password);
            }

            @Override
            protected void done() {
                try {
                    Operator operator = get();

                    if (operator != null) {
                        // 登录成功
                        loggedInUser = operator;
                        loginSuccessful = true;
                        dispose(); // 关闭对话框
                    } else {
                        // 登录失败
                        JOptionPane.showMessageDialog(
                                LoginDialog.this,
                                "用户名或密码错误！",
                                "登录失败",
                                JOptionPane.ERROR_MESSAGE
                        );

                        // 清空密码框并恢复按钮状态
                        passwordField.setText("");
                        passwordField.requestFocus();
                        loginButton.setEnabled(true);
                        loginButton.setText("登录");
                    }
                } catch (Exception ex) {
                    // 处理异常
                    JOptionPane.showMessageDialog(
                            LoginDialog.this,
                            "登录时发生错误: " + ex.getMessage(),
                            "系统错误",
                            JOptionPane.ERROR_MESSAGE
                    );

                    loginButton.setEnabled(true);
                    loginButton.setText("登录");
                }
            }
        };

        worker.execute();
    }

    // Getter方法
    public Operator getLoggedInUser() {
        return loggedInUser;
    }

    public boolean isLoginSuccessful() {
        return loginSuccessful;
    }
}