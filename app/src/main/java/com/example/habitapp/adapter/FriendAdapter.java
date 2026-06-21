package com.example.habitapp.adapter;

import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.habitapp.R;
import com.example.habitapp.database.AppDatabase;
import com.example.habitapp.entity.CheckRecord;
import com.example.habitapp.entity.Habit;
import com.example.habitapp.entity.User;
import com.example.habitapp.utils.DateUtils;

import java.util.ArrayList;
import java.util.List;

public class FriendAdapter extends RecyclerView.Adapter<FriendAdapter.ViewHolder> {
    private List<User> userList;
    private int currentUserId;
    private AppDatabase db;
    private OnAddFriendListener listener;

    public interface OnAddFriendListener {
        void onAdd(int friendId);
    }

    public FriendAdapter(List<User> list, int currentUserId, AppDatabase db, OnAddFriendListener listener) {
        this.userList = list;
        this.currentUserId = currentUserId;
        this.db = db;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_friend, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        User user = userList.get(position);
        holder.tvName.setText(user.getNickname());

        int maxDays = calcMaxContinuous();
        holder.tvMaxDays.setText("最长连续打卡 " + maxDays + " 天");

        boolean isFriend = db.friendDao().isFriend(currentUserId, user.getUserId()) > 0;
        if (isFriend) {
            holder.btnAdd.setText("已添加");
            holder.btnAdd.setEnabled(false);
            holder.btnAdd.setBackgroundTintList(ColorStateList.valueOf(0xFFBDBDBD));
        } else {
            holder.btnAdd.setText("加好友");
            holder.btnAdd.setEnabled(true);
            holder.btnAdd.setBackgroundTintList(ColorStateList.valueOf(0xFF4CAF50));
        }

        holder.btnAdd.setOnClickListener(v -> {
            if (listener != null && !isFriend) {
                listener.onAdd(user.getUserId());
            }
        });
    }

    private int calcMaxContinuous() {
        List<String> allDates = new ArrayList<>();
        List<Habit> habits = db.habitDao().getAllHabits();
        for (Habit habit : habits) {
            List<CheckRecord> records = db.recordDao().getRecordsByHabit(habit.getHabitId());
            for (CheckRecord record : records) {
                if (!allDates.contains(record.getCheckDate())) {
                    allDates.add(record.getCheckDate());
                }
            }
        }
        return DateUtils.calcContinuousDays(allDates);
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvMaxDays;
        Button btnAdd;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_friend_name);
            tvMaxDays = itemView.findViewById(R.id.tv_max_days);
            btnAdd = itemView.findViewById(R.id.btn_add_friend);
        }
    }
}