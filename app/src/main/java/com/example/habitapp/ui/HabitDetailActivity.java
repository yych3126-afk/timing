package com.example.habitapp.ui;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.habitapp.R;
import com.example.habitapp.adapter.RecordAdapter;
import com.example.habitapp.database.AppDatabase;
import com.example.habitapp.entity.CheckRecord;
import com.example.habitapp.entity.Habit;

import java.util.List;

public class HabitDetailActivity extends AppCompatActivity {
    private int habitId;
    private String habitName;
    private AppDatabase db;
    private TextView tvName, tvTotal, tvTarget;
    private RecyclerView rvRecord;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_habit_detail);

        habitId = getIntent().getIntExtra("habitId", -1);
        habitName = getIntent().getStringExtra("habitName");

        db = AppDatabase.getInstance(this);
        initView();
        loadData();
    }

    private void initView() {
        tvName = findViewById(R.id.tv_habit_name);
        tvTotal = findViewById(R.id.tv_total_count);
        tvTarget = findViewById(R.id.tv_target);
        rvRecord = findViewById(R.id.rv_record);
        rvRecord.setLayoutManager(new LinearLayoutManager(this));
        tvName.setText(habitName);
    }

    private void loadData() {
        Habit habit = db.habitDao().getHabitById(habitId);
        tvTarget.setText("目标 " + habit.getTargetDays() + " 天");

        List<CheckRecord> recordList = db.recordDao().getRecordsByHabit(habitId);
        tvTotal.setText("累计打卡 " + recordList.size() + " 次");

        RecordAdapter adapter = new RecordAdapter(recordList);
        rvRecord.setAdapter(adapter);
    }
}