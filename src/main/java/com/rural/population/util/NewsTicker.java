// NewsTicker.java
package com.rural.population.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class NewsTicker {
    private List<String> newsList;
    private int currentIndex = 0;
    private Timer timer;
    private boolean isRunning = false;

    public NewsTicker() {
        newsList = new ArrayList<>();
        initializeDefaultNews();
    }

    private void initializeDefaultNews() {
        newsList.add("欢迎使用农村人口统计系统！系统稳定运行中...");
        newsList.add("国家乡村振兴局发布最新扶贫政策，请及时查看");
        newsList.add("提醒：请定期更新贫困家庭信息，确保数据准确性");
        newsList.add("数据安全提示：请勿将账号密码告知他人，定期修改密码");
        newsList.add("系统通知：每周日22:00-24:00进行系统维护");
        newsList.add("最新消息：乡村振兴战略取得显著成效");
        newsList.add("温馨提示：请及时备份重要数据");
        newsList.add("通知：新版本系统即将上线，敬请期待");
    }

    public void addNews(String news) {
        if (news != null && !news.trim().isEmpty()) {
            newsList.add(news.trim());
        }
    }

    public void addNewsList(List<String> newsList) {
        if (newsList != null) {
            for (String news : newsList) {
                addNews(news);
            }
        }
    }

    public void removeNews(int index) {
        if (index >= 0 && index < newsList.size()) {
            newsList.remove(index);
            if (currentIndex >= newsList.size()) {
                currentIndex = 0;
            }
        }
    }

    public void clearNews() {
        newsList.clear();
        initializeDefaultNews();
        currentIndex = 0;
    }

    public String getNextNews() {
        if (newsList.isEmpty()) {
            return "暂无系统消息";
        }

        currentIndex = (currentIndex + 1) % newsList.size();
        return newsList.get(currentIndex);
    }

    public String getCurrentNews() {
        if (newsList.isEmpty()) {
            return "暂无系统消息";
        }

        return newsList.get(currentIndex);
    }

    public String getRandomNews() {
        if (newsList.isEmpty()) {
            return "暂无系统消息";
        }

        Random rand = new Random();
        return newsList.get(rand.nextInt(newsList.size()));
    }

    public List<String> getAllNews() {
        return new ArrayList<>(newsList);
    }

    public int getNewsCount() {
        return newsList.size();
    }

    // 启动滚动新闻（每30秒切换一次）
    public void startAutoScroll() {
        if (isRunning) {
            return;
        }

        timer = new Timer(true);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                getNextNews(); // 只是更新索引，不显示
            }
        }, 0, 30000); // 30秒

        isRunning = true;
    }

    public void stopAutoScroll() {
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
        isRunning = false;
    }

    public boolean isAutoScrollRunning() {
        return isRunning;
    }

    // 显示新闻横幅
    public void displayNewsBanner() {
        String news = getCurrentNews();
        int width = 80;

        System.out.println();
        System.out.println("=".repeat(width));
        System.out.println("最新消息: " + news);
        System.out.println("=".repeat(width));
        System.out.println();
    }

    // 显示多条新闻
    public void displayRecentNews(int count) {
        if (newsList.isEmpty()) {
            System.out.println("暂无系统消息");
            return;
        }

        System.out.println("\n=== 系统消息 (" + newsList.size() + "条) ===");
        int displayCount = Math.min(count, newsList.size());

        for (int i = 0; i < displayCount; i++) {
            System.out.println((i + 1) + ". " + newsList.get(i));
        }

        if (displayCount < newsList.size()) {
            System.out.println("... 还有 " + (newsList.size() - displayCount) + " 条消息");
        }
    }
}