package com.example.a26100059_emotilog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * RecyclerView adapter for displaying emotion logs.
 */
public class EmotionLogAdapter extends RecyclerView.Adapter<EmotionLogAdapter.ViewHolder> {
    
    private List<EmotionLog> emotionLogs;
    private SimpleDateFormat dateFormat;
    
    public EmotionLogAdapter(List<EmotionLog> emotionLogs) {
        this.emotionLogs = emotionLogs;
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    }
    
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_emotion_log, parent, false);
        return new ViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        EmotionLog log = emotionLogs.get(position);
        holder.tvEmoji.setText(log.getEmoji());
        holder.tvEmotionName.setText(log.getEmotionName());
        holder.tvTimestamp.setText(dateFormat.format(new Date(log.getTimestamp())));
    }
    
    @Override
    public int getItemCount() {
        return emotionLogs != null ? emotionLogs.size() : 0;
    }
    
    public void updateLogs(List<EmotionLog> newLogs) {
        this.emotionLogs = newLogs;
        notifyDataSetChanged();
    }
    
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvEmoji;
        TextView tvEmotionName;
        TextView tvTimestamp;
        
        ViewHolder(View itemView) {
            super(itemView);
            tvEmoji = itemView.findViewById(R.id.tvEmoji);
            tvEmotionName = itemView.findViewById(R.id.tvEmotionName);
            tvTimestamp = itemView.findViewById(R.id.tvTimestamp);
        }
    }
}

