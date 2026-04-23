// SwingLauncher.java - Swing启动器
package com.rural.population;

import com.formdev.flatlaf.FlatLightLaf;
import com.rural.population.swingui.MainFrame;
import javax.swing.*;
import java.awt.*;

public class SwingLauncher {
    public static void main(String[] args) {
        // 设置FlatLaf外观（现代界面）
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            System.err.println("无法加载FlatLaf外观，使用系统默认外观");
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        // 设置系统属性，改善Swing性能
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        // 在事件调度线程中启动Swing界面
        SwingUtilities.invokeLater(() -> {
            try {
                MainFrame mainFrame = new MainFrame();
                mainFrame.setVisible(true);

                // 显示启动画面（可选）
                showSplashScreen();

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                        "系统启动失败: " + e.getMessage(),
                        "启动错误",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private static void showSplashScreen() {
        // 简单的启动画面
        JWindow splashScreen = new JWindow();
        splashScreen.setSize(400, 300);
        splashScreen.setLocationRelativeTo(null);

        JLabel label = new JLabel("农村人口统计系统", SwingConstants.CENTER);
        label.setFont(new Font("微软雅黑", Font.BOLD, 24));
        splashScreen.add(label);

        splashScreen.setVisible(true);

        // 显示3秒后关闭
        Timer timer = new Timer(3000, e -> {
            splashScreen.dispose();
        });
        timer.setRepeats(false);
        timer.start();
    }
}