package com.example.a26100059_emotilog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/**
 * RecyclerView adapter for displaying emotion summaries.
 */
public class EmotionSummaryAdapter extends RecyclerView.Adapter<EmotionSummaryAdapter.ViewHolder> {
    
    private List<EmotionSummary> summaries;
    
    public EmotionSummaryAdapter(List<EmotionSummary> summaries) {
        this.summaries = summaries;
    }
    
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_emotion_summary, parent, false);
        return new ViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        EmotionSummary summary = summaries.get(position);
        holder.tvEmoji.setText(summary.getEmoji());
        holder.tvEmotionName.setText(summary.getEmotionName());
        holder.tvCount.setText(String.valueOf(summary.getCount()));
    }
    
    @Override
    public int getItemCount() {
        return summaries != null ? summaries.size() : 0;
    }
    
    public void updateSummaries(List<EmotionSummary> newSummaries) {
        this.summaries = newSummaries;
        notifyDataSetChanged();
    }
    
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvEmoji;
        TextView tvEmotionName;
        TextView tvCount;
        
        ViewHolder(View itemView) {
            super(itemView);
            tvEmoji = itemView.findViewById(R.id.tvEmoji);
            tvEmotionName = itemView.findViewById(R.id.tvEmotionName);
            tvCount = itemView.findViewById(R.id.tvCount);
        }
    }
}

