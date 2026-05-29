package com.example.a26100059_emotilog;

/**
 * Data class for emotion summary statistics.
 * Used to display daily emotion counts.
 * This is a POJO for Room query results.
 */
public class EmotionSummary {
    public String emotionName;
    public String emoji;
    public int count;
    
    public EmotionSummary() {
    }
    
    public EmotionSummary(String emotionName, String emoji, int count) {
        this.emotionName = emotionName;
        this.emoji = emoji;
        this.count = count;
    }
    
    public String getEmotionName() {
        return emotionName;
    }
    
    public void setEmotionName(String emotionName) {
        this.emotionName = emotionName;
    }
    
    public String getEmoji() {
        return emoji;
    }
    
    public void setEmoji(String emoji) {
        this.emoji = emoji;
    }
    
    public int getCount() {
        return count;
    }
    
    public void setCount(int count) {
        this.count = count;
    }
}

