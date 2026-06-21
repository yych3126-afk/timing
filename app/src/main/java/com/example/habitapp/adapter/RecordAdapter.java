package com.example.habitapp.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.habitapp.R;
import com.example.habitapp.entity.CheckRecord;

import java.util.List;

public class RecordAdapter extends RecyclerView.Adapter<RecordAdapter.RecordViewHolder> {
    private List<CheckRecord> recordList;

    public RecordAdapter(List<CheckRecord> list) {
        this.recordList = list;
    }

    @NonNull
    @Override
    public RecordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_record, parent, false);
        return new RecordViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecordViewHolder holder, int position) {
        CheckRecord record = recordList.get(position);
        holder.tvDate.setText(record.getCheckDate());

        if (record.getIsMakeup() == 1) {
            holder.tvMakeup.setText("补卡");
            holder.tvMakeup.setTextColor(Color.parseColor("#FF9800"));
            holder.tvMakeup.setBackgroundColor(Color.parseColor("#FFF3E0"));
        } else {
            holder.tvMakeup.setText("正常打卡");
            holder.tvMakeup.setTextColor(Color.parseColor("#4CAF50"));
            holder.tvMakeup.setBackgroundColor(Color.parseColor("#E8F5E9"));
        }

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

    static class RecordViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvMakeup, tvRemark;

        public RecordViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tv_record_date);
            tvMakeup = itemView.findViewById(R.id.tv_is_makeup);
            tvRemark = itemView.findViewById(R.id.tv_record_remark);
        }
    }
}