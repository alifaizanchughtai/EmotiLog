package com.example.a26100059_emotilog;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

/**
 * Data Access Object for EmotionLog entity.
 * Provides methods to interact with the emotion_logs table.
 */
@Dao
public interface EmotionLogDao {
    
    /**
     * Insert a new emotion log entry.
     */
    @Insert
    void insert(EmotionLog emotionLog);
    
    /**
     * Get all emotion logs ordered by timestamp (newest first).
     */
    @Query("SELECT * FROM emotion_logs ORDER BY timestamp DESC")
    List<EmotionLog> getAllLogs();
    
    /**
     * Get all emotion logs for a specific day (used to calculate summary).
     */
    @Query("SELECT * FROM emotion_logs WHERE timestamp >= :startOfDay AND timestamp < :endOfDay")
    List<EmotionLog> getLogsForDayRange(long startOfDay, long endOfDay);
    
    /**
     * Delete all emotion logs for today.
     */
    @Query("DELETE FROM emotion_logs WHERE timestamp >= :startOfDay AND timestamp < :endOfDay")
    void deleteLogsForDay(long startOfDay, long endOfDay);
}

