package com.example.habitapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.habitapp.R;
import com.example.habitapp.entity.Habit;

import java.util.List;

/**
 * 首页习惯列表适配器
 */
public class HabitAdapter extends RecyclerView.Adapter<adapter.HabitViewHolder> {
    private List<Habit> habitList;
    private OnCheckClickListener listener;
    private List<Integer> checkedList; // 今日已打卡的习惯ID

    public interface OnCheckClickListener {
        void onCheckClick(int position);
    }

    public HabitAdapter(List<Habit> habitList, List<Integer> checkedList, OnCheckClickListener listener) {
        this.habitList = habitList;
        this.checkedList = checkedList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public HabitViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_habit, parent, false);
        return new HabitViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HabitViewHolder holder, int position) {
        Habit habit = habitList.get(position);
        holder.tvName.setText(habit.getHabitName());
        holder.tvCategory.setText("分类：" + habit.getCategory());
        holder.tvTarget.setText("目标：" + habit.getTargetDays() + "天");

        // 判断今日是否已打卡
        boolean isChecked = checkedList.contains(habit.getHabitId());
        if (isChecked) {
            holder.btnCheck.setText("已打卡");
            holder.btnCheck.setEnabled(false);
            holder.btnCheck.setBackgroundResource(R.drawable.btn_checked_bg);
        } else {
            holder.btnCheck.setText("打卡");
            holder.btnCheck.setEnabled(true);
            holder.btnCheck.setBackgroundResource(R.drawable.btn_normal_bg);
        }

        holder.btnCheck.setOnClickListener(v -> {
            if (listener != null && !isChecked) {
                listener.onCheckClick(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return habitList.size();
    }

    static class HabitViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvCategory, tvTarget;
        Button btnCheck;

        public HabitViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_habit_name);
            tvCategory = itemView.findViewById(R.id.tv_habit_category);
            tvTarget = itemView.findViewById(R.id.tv_habit_target);
            btnCheck = itemView.findViewById(R.id.btn_check);
        }
    }
}