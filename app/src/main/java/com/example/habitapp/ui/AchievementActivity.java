package com.example.habitapp.ui;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.habitapp.R;
import com.example.habitapp.adapter.AchievementAdapter;
import com.example.habitapp.database.AppDatabase;
import com.example.habitapp.entity.Achievement;

import java.util.List;

public class AchievementActivity extends AppCompatActivity {
    private RecyclerView rvAchievement;
    private TextView tvCount;
    private AppDatabase db;
    private List<Achievement> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_achievement);

        db = AppDatabase.getInstance(this);
        initView();
        loadData();
    }

    private void initView() {
        rvAchievement = findViewById(R.id.rv_achievement);
        tvCount = findViewById(R.id.tv_achievement_count);
        rvAchievement.setLayoutManager(new LinearLayoutManager(this));
    }

    private void loadData() {
        list = db.achievementDao().getAllAchievements();
        int unlockedCount = db.achievementDao().getUnlockedCount();
        tvCount.setText("已解锁 " + unlockedCount + " / " + list.size() + " 个成就");

        AchievementAdapter adapter = new AchievementAdapter(list);
        rvAchievement.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }
}