package com.example.habitapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.habitapp.R;
import com.example.habitapp.database.AppDatabase;
import com.example.habitapp.entity.Habit;

import java.util.List;

public class HabitAdapter extends RecyclerView.Adapter<HabitAdapter.HabitViewHolder> {
    private List<Habit> habitList;
    private List<Integer> checkedList;
    private OnCheckClickListener checkListener;
    private OnItemClickListener itemClickListener;
    private AppDatabase db;

    public interface OnCheckClickListener {
        void onCheckClick(int position);
    }

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public HabitAdapter(List<Habit> habitList, List<Integer> checkedList,
                        OnCheckClickListener checkListener, AppDatabase db) {
        this.habitList = habitList;
        this.checkedList = checkedList;
        this.checkListener = checkListener;
        this.db = db;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.itemClickListener = listener;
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

        // 目标达成显示删除线
        int checkCount = db.recordDao().getCheckCountByHabit(habit.getHabitId());
        if (checkCount >= habit.getTargetDays()) {
            holder.tvName.getPaint().setFlags(holder.tvName.getPaint().getFlags() | android.graphics.Paint.STRIKE_THRU_TEXT_FLAG);
            holder.tvName.setTextColor(0xFF999999);
        } else {
            holder.tvName.getPaint().setFlags(holder.tvName.getPaint().getFlags() & (~android.graphics.Paint.STRIKE_THRU_TEXT_FLAG));
            holder.tvName.setTextColor(0xFF333333);
        }

        // 打卡按钮状态
        boolean isChecked = checkedList.contains(habit.getHabitId());
        if (isChecked) {
            holder.btnCheck.setText("已打卡");
            holder.btnCheck.setEnabled(false);
        } else {
            holder.btnCheck.setText("打卡");
            holder.btnCheck.setEnabled(true);
        }

        holder.btnCheck.setOnClickListener(v -> {
            if (checkListener != null && !isChecked) {
                checkListener.onCheckClick(position);
            }
        });

        // 卡片点击跳转详情
        holder.itemView.setOnClickListener(v -> {
            if (itemClickListener != null) {
                itemClickListener.onItemClick(position);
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