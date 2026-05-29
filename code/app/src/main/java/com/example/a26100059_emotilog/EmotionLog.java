package com.example.a26100059_emotilog;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Entity class representing an emotion log entry.
 * Stores emotion name, emoji, and timestamp.
 */
@Entity(tableName = "emotion_logs")
public class EmotionLog {
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    private String emotionName;
    private String emoji;
    private long timestamp;
    
    public EmotionLog() {
    }
    
    public EmotionLog(String emotionName, String emoji, long timestamp) {
        this.emotionName = emotionName;
        this.emoji = emoji;
        this.timestamp = timestamp;
    }
    
    public long getId() {
        return id;
    }
    
    public void setId(long id) {
        this.id = id;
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
    
    public long getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}

