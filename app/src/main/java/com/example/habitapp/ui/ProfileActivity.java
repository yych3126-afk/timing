package com.example.habitapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.habitapp.R;
import com.example.habitapp.database.AppDatabase;
import com.example.habitapp.utils.DateUtils;

import java.util.List;

public class ProfileActivity extends AppCompatActivity {
    private TextView tvTotalCheck, tvContinuous, tvHabitCount, tvAchievement;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        db = AppDatabase.getInstance(this);
        initView();
        loadStatistics();

        // 好友排行入口点击事件
        findViewById(R.id.tv_friend_rank).setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, FriendActivity.class));
        });
    }

    private void initView() {
        tvTotalCheck = findViewById(R.id.tv_total_check);
        tvContinuous = findViewById(R.id.tv_continuous_days);
        tvHabitCount = findViewById(R.id.tv_habit_count);
        tvAchievement = findViewById(R.id.tv_achievement_num);
    }

    private void loadStatistics() {
        // 累计打卡次数
        int totalCount = db.recordDao().getTotalCheckCount();
        tvTotalCheck.setText(String.valueOf(totalCount));

        // 连续打卡天数
        List<String> allDates = db.recordDao().getAllCheckDates();
        int continuous = DateUtils.calcContinuousDays(allDates);
        tvContinuous.setText(String.valueOf(continuous));

        // 习惯数量
        int habitCount = db.habitDao().getAllHabits().size();
        tvHabitCount.setText(String.valueOf(habitCount));

        // 已解锁成就数量
        int achievementCount = db.achievementDao().getUnlockedCount();
        tvAchievement.setText(String.valueOf(achievementCount));
    }

    @Override
    protected void onResume() {
        super.onResume();
        // 返回页面刷新统计数据
        loadStatistics();
    }
}