// BackgroundMusic.java
package com.rural.population.util;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class BackgroundMusic {
    private Clip clip;
    private boolean isPlaying = false;
    private String currentMusicFile;

    public void playMusic(String filePath) {
        if (isPlaying && filePath.equals(currentMusicFile)) {
            // 已经在播放同一首音乐
            return;
        }

        // 停止当前音乐
        stopMusic();

        try {
            File musicFile = new File(filePath);
            if (!musicFile.exists()) {
                System.out.println("音乐文件不存在: " + filePath);
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(musicFile);
            clip = AudioSystem.getClip();
            clip.open(audioStream);

            // 设置循环播放
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();

            isPlaying = true;
            currentMusicFile = filePath;
            System.out.println("背景音乐开始播放: " + filePath);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println("无法播放背景音乐: " + e.getMessage());
        }
    }

    public void stopMusic() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
            clip.close();
            isPlaying = false;
            System.out.println("背景音乐已停止");
        }
    }

    public void toggleMusic() {
        if (isPlaying) {
            stopMusic();
        } else if (currentMusicFile != null) {
            playMusic(currentMusicFile);
        } else {
            System.out.println("没有设置音乐文件");
        }
    }

    public void setVolume(float volume) {
        if (clip != null) {
            FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            float dB = (float) (Math.log(volume) / Math.log(10.0) * 20.0);
            gainControl.setValue(dB);
        }
    }

    public boolean isPlaying() {
        return isPlaying;
    }
}