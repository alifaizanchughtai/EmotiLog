package com.example.a26100059_emotilog;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Summary Activity - Daily Summary Screen
 * Displays daily counts/frequencies of each emotion.
 */
public class SummaryActivity extends AppCompatActivity {
    
    private RecyclerView recyclerViewSummary;
    private TextView tvSummaryDate;
    private EmotionSummaryAdapter adapter;
    private AppDatabase database;
    private EmotionLogDao emotionLogDao;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Hide action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        
        setContentView(R.layout.activity_summary);
        
        // Initialize database
        database = AppDatabase.getDatabase(this);
        emotionLogDao = database.emotionLogDao();
        
        // Set up views
        tvSummaryDate = findViewById(R.id.tvSummaryDate);
        recyclerViewSummary = findViewById(R.id.recyclerViewSummary);
        recyclerViewSummary.setLayoutManager(new LinearLayoutManager(this));
        
        adapter = new EmotionSummaryAdapter(null);
        recyclerViewSummary.setAdapter(adapter);
        
        // Set up bottom navigation
        setupBottomNavigation();
        
        // Set date text
        SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, MMMM d, yyyy", Locale.getDefault());
        tvSummaryDate.setText("Today - " + dateFormat.format(new Date()));
        
        // Load summary
        loadSummary();
    }
    
    /**
     * Set up bottom navigation bar.
     */
    private void setupBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(R.id.nav_summary);
        
        bottomNav.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    Intent intent = new Intent(SummaryActivity.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                    return true;
                } else if (itemId == R.id.nav_logs) {
                    Intent intent = new Intent(SummaryActivity.this, LogActivity.class);
                    startActivity(intent);
                    finish();
                    return true;
                } else if (itemId == R.id.nav_summary) {
                    // Already on summary page
                    return true;
                }
                return false;
            }
        });
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        // Reload summary when returning to this activity
        loadSummary();
    }
    
    /**
     * Load daily emotion summary from database.
     */
    private void loadSummary() {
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
                
                // Get all logs for today
                List<EmotionLog> logs = emotionLogDao.getLogsForDayRange(startOfDay, endOfDay);
                
                // Calculate summary by grouping emotions
                Map<String, EmotionSummary> summaryMap = new HashMap<>();
                for (EmotionLog log : logs) {
                    String key = log.getEmotionName();
                    if (summaryMap.containsKey(key)) {
                        EmotionSummary summary = summaryMap.get(key);
                        summary.setCount(summary.getCount() + 1);
                    } else {
                        summaryMap.put(key, new EmotionSummary(
                            log.getEmotionName(),
                            log.getEmoji(),
                            1
                        ));
                    }
                }
                
                // Convert map to list
                List<EmotionSummary> summaries = new ArrayList<>(summaryMap.values());
                
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        adapter.updateSummaries(summaries);
                    }
                });
            }
        }).start();
    }
}

