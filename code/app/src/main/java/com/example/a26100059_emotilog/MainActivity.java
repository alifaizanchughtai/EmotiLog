package com.example.a26100059_emotilog;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

/**
 * Main Activity - Emotion Logger Screen
 * Displays a 3x3 grid of emotion buttons and navigation buttons.
 */
public class MainActivity extends AppCompatActivity {
    
    private AppDatabase database;
    private EmotionLogDao emotionLogDao;
    
    // Map to store emotion data (emoji, name)
    private Map<Integer, EmotionData> emotionMap;
    
    // Single Toast instance to cancel previous toasts
    private Toast currentToast;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Hide action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        
        setContentView(R.layout.activity_main);
        
        // Initialize database
        database = AppDatabase.getDatabase(this);
        emotionLogDao = database.emotionLogDao();
        
        // Initialize emotion map
        initializeEmotionMap();
        
        // Set up emotion buttons
        setupEmotionButtons();
        
        // Set up delete button
        setupDeleteButton();
        
        // Set up bottom navigation
        setupBottomNavigation();
    }
    
    /**
     * Initialize the emotion map with emoji and name data.
     */
    private void initializeEmotionMap() {
        emotionMap = new HashMap<>();
        emotionMap.put(R.id.btnHappy, new EmotionData("😊", "Happy"));
        emotionMap.put(R.id.btnSad, new EmotionData("😢", "Sad"));
        emotionMap.put(R.id.btnAngry, new EmotionData("😠", "Angry"));
        emotionMap.put(R.id.btnExcited, new EmotionData("🤩", "Excited"));
        emotionMap.put(R.id.btnCalm, new EmotionData("😌", "Calm"));
        emotionMap.put(R.id.btnGrateful, new EmotionData("🙏", "Grateful"));
        emotionMap.put(R.id.btnStressed, new EmotionData("😖", "Stressed"));
        emotionMap.put(R.id.btnTired, new EmotionData("😴", "Tired"));
        emotionMap.put(R.id.btnConfident, new EmotionData("😎", "Confident"));
    }
    
    /**
     * Set up click listeners for all emotion buttons.
     */
    private void setupEmotionButtons() {
        for (Map.Entry<Integer, EmotionData> entry : emotionMap.entrySet()) {
            Button button = findViewById(entry.getKey());
            EmotionData emotionData = entry.getValue();
            
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    logEmotion(emotionData.emoji, emotionData.name);
                }
            });
        }
    }
    
    /**
     * Set up delete button with confirmation dialog.
     */
    private void setupDeleteButton() {
        Button btnDelete = findViewById(R.id.btnDeleteLogs);
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDeleteConfirmationDialog();
            }
        });
    }
    
    /**
     * Show confirmation dialog before deleting logs.
     */
    private void showDeleteConfirmationDialog() {
        new AlertDialog.Builder(this)
            .setTitle("Delete Logs")
            .setMessage("Are you sure you want to delete the logs for today?")
            .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    deleteTodayLogs();
                }
            })
            .setNegativeButton("No", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    // Do nothing, just dismiss dialog
                }
            })
            .show();
    }
    
    /**
     * Delete all logs for today.
     */
    private void deleteTodayLogs() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                // Get start and end of today
                Calendar calendar = Calendar.getInstance();
                calendar.set(Calendar.HOUR_OF_DAY, 0);
                calendar.set(Calendar.MINUTE, 0);
                calendar.set(Calendar.SECOND, 0);
                calendar.set(Calendar.MILLISECOND, 0);
                long startOfDay = calendar.getTimeInMillis();
                
                calendar.add(Calendar.DAY_OF_MONTH, 1);
                long endOfDay = calendar.getTimeInMillis();
                
                // Delete logs for today
                emotionLogDao.deleteLogsForDay(startOfDay, endOfDay);
                
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(MainActivity.this, "Today's logs deleted", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        }).start();
    }
    
    /**
     * Set up bottom navigation bar.
     */
    private void setupBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(R.id.nav_home);
        
        bottomNav.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    // Already on home page
                    return true;
                } else if (itemId == R.id.nav_logs) {
                    Intent intent = new Intent(MainActivity.this, LogActivity.class);
                    startActivity(intent);
                    return true;
                } else if (itemId == R.id.nav_summary) {
                    Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
                    startActivity(intent);
                    return true;
                }
                return false;
            }
        });
    }
    
    /**
     * Log an emotion with current timestamp.
     */
    private void logEmotion(String emoji, String emotionName) {
        long timestamp = System.currentTimeMillis();
        EmotionLog log = new EmotionLog(emotionName, emoji, timestamp);
        
        // Cancel previous toast if exists
        if (currentToast != null) {
            currentToast.cancel();
        }
        
        // Show toast notification
        currentToast = Toast.makeText(this, emotionName + " Emotion Logged", Toast.LENGTH_SHORT);
        currentToast.show();
        
        // Insert into database
        new Thread(new Runnable() {
            @Override
            public void run() {
                emotionLogDao.insert(log);
            }
        }).start();
    }
    
    /**
     * Helper class to store emotion data.
     */
    private static class EmotionData {
        String emoji;
        String name;
        
        EmotionData(String emoji, String name) {
            this.emoji = emoji;
            this.name = name;
        }
    }
}

