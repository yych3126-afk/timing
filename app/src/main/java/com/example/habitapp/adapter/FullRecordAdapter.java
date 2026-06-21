package com.example.habitapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.habitapp.R;
import com.example.habitapp.database.AppDatabase;
import com.example.habitapp.entity.CheckRecord;

import java.util.List;

public class FullRecordAdapter extends RecyclerView.Adapter<FullRecordAdapter.ViewHolder> {
    private List<CheckRecord> recordList;
    private AppDatabase db;

    public FullRecordAdapter(List<CheckRecord> list, AppDatabase db) {
        this.recordList = list;
        this.db = db;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_full_record, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CheckRecord record = recordList.get(position);
        String habitName = db.habitDao().getHabitById(record.getHabitId()).getHabitName();
        holder.tvName.setText(habitName);
        holder.tvDate.setText(record.getCheckDate());

        if (record.getRemark() == null || record.getRemark().isEmpty()) {
            holder.tvRemark.setText("无备注");
        } else {
            holder.tvRemark.setText(record.getRemark());
        }
    }

    @Override
    public int getItemCount() {
        return recordList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDate, tvRemark;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_habit_name);
            tvDate = itemView.findViewById(R.id.tv_date);
            tvRemark = itemView.findViewById(R.id.tv_remark);
        }
    }
}