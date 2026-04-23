// ConfirmDialog.java - 确认对话框
package com.rural.population.swingui.dialogs;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConfirmDialog extends JDialog {
    private boolean confirmed = false;

    public ConfirmDialog(Frame parent, String title, String message) {
        super(parent, title, true);
        initComponents(message);
    }

    private void initComponents(String message) {
        setSize(400, 200);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout());

        // 消息面板
        JPanel messagePanel = new JPanel(new BorderLayout(20, 20));
        messagePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 图标
        JLabel iconLabel = new JLabel(new ImageIcon("icons/warning.png"));
        messagePanel.add(iconLabel, BorderLayout.WEST);

        // 消息文本
        JTextArea messageArea = new JTextArea(message);
        messageArea.setEditable(false);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setBackground(getBackground());
        messageArea.setFont(new Font("宋体", Font.PLAIN, 14));
        messagePanel.add(messageArea, BorderLayout.CENTER);

        add(messagePanel, BorderLayout.CENTER);

        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        JButton yesButton = new JButton("确认");
        yesButton.setBackground(new Color(231, 76, 60));
        yesButton.setForeground(Color.WHITE);
        yesButton.setPreferredSize(new Dimension(80, 30));

        JButton noButton = new JButton("取消");
        noButton.setPreferredSize(new Dimension(80, 30));

        yesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                confirmed = true;
                dispose();
            }
        });

        noButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                confirmed = false;
                dispose();
            }
        });

        buttonPanel.add(yesButton);
        buttonPanel.add(noButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // 设置默认按钮
        getRootPane().setDefaultButton(noButton);
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    // 静态方法，方便调用
    public static boolean showConfirmDialog(Component parent, String title, String message) {
        ConfirmDialog dialog = new ConfirmDialog(
                (Frame) SwingUtilities.getWindowAncestor(parent),
                title,
                message
        );
        dialog.setVisible(true);
        return dialog.isConfirmed();
    }
}