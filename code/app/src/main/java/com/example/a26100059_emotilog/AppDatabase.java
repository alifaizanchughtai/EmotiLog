package com.example.a26100059_emotilog;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

/**
 * Room database class for the EmotiLog app.
 * Manages the emotion logs database.
 */
@Database(entities = {EmotionLog.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    
    public abstract EmotionLogDao emotionLogDao();
    
    private static volatile AppDatabase INSTANCE;
    
    /**
     * Get singleton instance of the database.
     */
    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "emotilog_database")
                            .allowMainThreadQueries() // For simplicity, allow main thread queries
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}

