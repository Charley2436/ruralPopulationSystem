// Main.java
package com.rural.population;

import com.rural.population.swingui.MainFrame;
import com.rural.population.view.LoginView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("        农村人口统计系统 v1.0");
        System.out.println("=========================================");
        System.out.println("系统初始化中...");

        // 可选功能：播放背景音乐
        /*
        try {
            BackgroundMusic music = new BackgroundMusic();
            music.playMusic("background.wav");
        } catch (Exception e) {
            System.out.println("背景音乐加载失败，但不影响系统运行");
        }
        */

        // 显示滚动新闻
        System.out.println("最新消息：欢迎使用农村人口统计系统！");

        // 启动登录界面
        LoginView loginView = new LoginView();
        loginView.showLogin();

        /*// 设置Swing外观为系统默认
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 在事件调度线程中启动Swing界面
        SwingUtilities.invokeLater(() -> {
            System.out.println("启动农村人口统计系统 - Swing版");
            new MainFrame().setVisible(true);
        });*/
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 在事件调度线程中启动
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}