// MessageDialog.java - 消息对话框
package com.rural.population.swingui.dialogs;

import javax.swing.*;
import java.awt.*;

public class MessageDialog {

    public static void showInfoDialog(Component parent, String title, String message) {
        JOptionPane.showMessageDialog(parent, message, title,
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showErrorDialog(Component parent, String title, String message) {
        JOptionPane.showMessageDialog(parent, message, title,
                JOptionPane.ERROR_MESSAGE);
    }

    public static void showWarningDialog(Component parent, String title, String message) {
        JOptionPane.showMessageDialog(parent, message, title,
                JOptionPane.WARNING_MESSAGE);
    }

    public static void showSuccessDialog(Component parent, String message) {
        showInfoDialog(parent, "操作成功", message);
    }

    public static void showErrorDialog(Component parent, String message) {
        showErrorDialog(parent, "操作失败", message);
    }

    // 自定义图标的消息对话框
    public static void showCustomDialog(Component parent, String title,
                                        String message, String iconPath) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(parent),
                title, true);
        dialog.setSize(400, 200);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 图标
        JLabel iconLabel = new JLabel(new ImageIcon(iconPath));
        panel.add(iconLabel, BorderLayout.WEST);

        // 消息
        JTextArea messageArea = new JTextArea(message);
        messageArea.setEditable(false);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setBackground(panel.getBackground());
        panel.add(messageArea, BorderLayout.CENTER);

        // 确定按钮
        JButton okButton = new JButton("确定");
        okButton.addActionListener(e -> dialog.dispose());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(okButton);

        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
}