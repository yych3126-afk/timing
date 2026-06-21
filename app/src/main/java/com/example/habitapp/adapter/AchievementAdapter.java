package com.example.habitapp.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.habitapp.R;
import com.example.habitapp.entity.Achievement;

import java.util.List;

public class AchievementAdapter extends RecyclerView.Adapter<AchievementAdapter.AchievementViewHolder> {
    private List<Achievement> achievementList;

    public AchievementAdapter(List<Achievement> list) {
        this.achievementList = list;
    }

    @NonNull
    @Override
    public AchievementViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_achievement, parent, false);
        return new AchievementViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AchievementViewHolder holder, int position) {
        Achievement item = achievementList.get(position);
        holder.tvName.setText(item.getName());
        holder.tvDesc.setText(item.getDescription());

        if (item.getIsUnlocked() == 1) {
            holder.tvStatus.setText("已解锁");
            holder.tvStatus.setTextColor(Color.parseColor("#4CAF50"));
            holder.tvStatus.setBackgroundColor(Color.parseColor("#E8F5E9"));
            holder.itemView.setAlpha(1.0f);
        } else {
            holder.tvStatus.setText("未解锁");
            holder.tvStatus.setTextColor(Color.parseColor("#999999"));
            holder.tvStatus.setBackgroundColor(Color.parseColor("#F5F5F5"));
            holder.itemView.setAlpha(0.6f);
        }
    }

    @Override
    public int getItemCount() {
        return achievementList.size();
    }

    static class AchievementViewHolder extends RecyclerView.ViewHolder {
        TextView tvIcon, tvName, tvDesc, tvStatus;

        public AchievementViewHolder(@NonNull View itemView) {
            super(itemView);
            tvIcon = itemView.findViewById(R.id.tv_achievement_icon);
            tvName = itemView.findViewById(R.id.tv_achievement_name);
            tvDesc = itemView.findViewById(R.id.tv_achievement_desc);
            tvStatus = itemView.findViewById(R.id.tv_achievement_status);
        }
    }
}