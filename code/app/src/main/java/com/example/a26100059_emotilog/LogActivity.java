package com.example.a26100059_emotilog;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.List;

/**
 * Log Activity - Emotion Events List Screen
 * Displays a scrollable list of all logged emotion events.
 */
public class LogActivity extends AppCompatActivity {
    
    private RecyclerView recyclerViewLogs;
    private EmotionLogAdapter adapter;
    private AppDatabase database;
    private EmotionLogDao emotionLogDao;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Hide action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        
        setContentView(R.layout.activity_log);
        
        // Initialize database
        database = AppDatabase.getDatabase(this);
        emotionLogDao = database.emotionLogDao();
        
        // Set up RecyclerView
        recyclerViewLogs = findViewById(R.id.recyclerViewLogs);
        recyclerViewLogs.setLayoutManager(new LinearLayoutManager(this));
        
        adapter = new EmotionLogAdapter(null);
        recyclerViewLogs.setAdapter(adapter);
        
        // Set up bottom navigation
        setupBottomNavigation();
        
        // Load logs
        loadLogs();
    }
    
    /**
     * Set up bottom navigation bar.
     */
    private void setupBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(R.id.nav_logs);
        
        bottomNav.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    Intent intent = new Intent(LogActivity.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                    return true;
                } else if (itemId == R.id.nav_logs) {
                    // Already on logs page
                    return true;
                } else if (itemId == R.id.nav_summary) {
                    Intent intent = new Intent(LogActivity.this, SummaryActivity.class);
                    startActivity(intent);
                    finish();
                    return true;
                }
                return false;
            }
        });
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        // Reload logs when returning to this activity
        loadLogs();
    }
    
    /**
     * Load all emotion logs from database.
     */
    private void loadLogs() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                List<EmotionLog> logs = emotionLogDao.getAllLogs();
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        adapter.updateLogs(logs);
                    }
                });
            }
        }).start();
    }
}

