package com.example.habitapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.habitapp.R;
import com.example.habitapp.adapter.HabitAdapter;
import com.example.habitapp.database.AppDatabase;
import com.example.habitapp.entity.Achievement;
import com.example.habitapp.entity.CheckRecord;
import com.example.habitapp.entity.Habit;
import com.example.habitapp.utils.DateUtils;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView rvHabit;
    private TextView tvContinuous, tvTotal;
    private FloatingActionButton fabAdd;
    private BottomNavigationView bottomNav;

    private AppDatabase db;
    private List<Habit> habitList;
    private List<Integer> checkedList;
    private HabitAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = AppDatabase.getInstance(this);
        initView();
        initAchievements();
        loadData();

        // 悬浮按钮：添加习惯
        fabAdd.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, HabitEditActivity.class));
        });

        // 底部导航切换
        bottomNav.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                if (id == R.id.nav_home) {
                    return true;
                } else if (id == R.id.nav_statistics) {
                    startActivity(new Intent(MainActivity.this, StatisticsActivity.class));
                    return false;
                } else if (id == R.id.nav_achievement) {
                    startActivity(new Intent(MainActivity.this, AchievementActivity.class));
                    return false;
                } else if (id == R.id.nav_profile) {
                    startActivity(new Intent(MainActivity.this, ProfileActivity.class));
                    return false;
                }
                return false;
            }
        });
    }

    private void initView() {
        rvHabit = findViewById(R.id.rv_habit);
        tvContinuous = findViewById(R.id.tv_continuous);
        tvTotal = findViewById(R.id.tv_total);
        fabAdd = findViewById(R.id.fab_add);
        bottomNav = findViewById(R.id.bottom_nav);
        bottomNav.setSelectedItemId(R.id.nav_home);
        rvHabit.setLayoutManager(new LinearLayoutManager(this));
    }

    private void loadData() {
        // 从数据库查询所有有效习惯
        habitList = db.habitDao().getAllHabits();
        checkedList = new ArrayList<>();
        String today = DateUtils.getTodayStr();

        // 标记今日已打卡的习惯
        for (Habit habit : habitList) {
            int count = db.recordDao().isCheckedToday(habit.getHabitId(), today);
            if (count > 0) {
                checkedList.add(habit.getHabitId());
            }
        }

        // 初始化适配器，传入4个参数
        adapter = new HabitAdapter(habitList, checkedList, position -> {
            doCheckIn(position);
        }, db);

        // 卡片点击跳转习惯详情页
        adapter.setOnItemClickListener(position -> {
            Intent intent = new Intent(MainActivity.this, HabitDetailActivity.class);
            intent.putExtra("habitId", habitList.get(position).getHabitId());
            intent.putExtra("habitName", habitList.get(position).getHabitName());
            startActivity(intent);
        });

        rvHabit.setAdapter(adapter);
        updateTopData();
    }

    // 执行打卡逻辑
    private void doCheckIn(int position) {
        Habit habit = habitList.get(position);
        String today = DateUtils.getTodayStr();

        CheckRecord record = new CheckRecord(
                habit.getHabitId(),
                today,
                "",
                0,
                System.currentTimeMillis()
        );
        db.recordDao().insertRecord(record);

        Toast.makeText(this, "打卡成功！", Toast.LENGTH_SHORT).show();
        loadData();
        checkAchievement();
    }

    // 更新顶部统计数据
    private void updateTopData() {
        int total = db.recordDao().getTotalCheckCount();
        tvTotal.setText(String.valueOf(total));

        List<String> allDates = db.recordDao().getAllCheckDates();
        int continuous = DateUtils.calcContinuousDays(allDates);
        tvContinuous.setText(String.valueOf(continuous));
    }

    // 首次启动初始化成就数据
    private void initAchievements() {
        int count = db.achievementDao().getAllAchievements().size();
        if (count == 0) {
            db.achievementDao().insertAchievement(
                    new Achievement("初露锋芒", "完成首次打卡", 0, 0, 2)
            );
            db.achievementDao().insertAchievement(
                    new Achievement("七日坚持", "连续打卡7天", 0, 0, 1)
            );
            db.achievementDao().insertAchievement(
                    new Achievement("月度达人", "连续打卡30天", 0, 0, 1)
            );
            db.achievementDao().insertAchievement(
                    new Achievement("百次打卡", "累计打卡100次", 0, 0, 2)
            );
        }
    }

    // 检查并解锁成就
    private void checkAchievement() {
        List<String> allDates = db.recordDao().getAllCheckDates();
        int continuous = DateUtils.calcContinuousDays(allDates);
        int total = db.recordDao().getTotalCheckCount();

        List<Achievement> list = db.achievementDao().getAllAchievements();
        for (Achievement ach : list) {
            if (ach.getIsUnlocked() == 1) continue;

            boolean unlock = false;
            if (ach.getName().equals("初露锋芒") && total >= 1) unlock = true;
            if (ach.getName().equals("七日坚持") && continuous >= 7) unlock = true;
            if (ach.getName().equals("月度达人") && continuous >= 30) unlock = true;
            if (ach.getName().equals("百次打卡") && total >= 100) unlock = true;

            if (unlock) {
                ach.setIsUnlocked(1);
                ach.setUnlockTime(System.currentTimeMillis());
                db.achievementDao().updateAchievement(ach);
                Toast.makeText(this, "解锁成就：" + ach.getName(), Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
        // 返回首页时强制选中底部首页按钮
        bottomNav.setSelectedItemId(R.id.nav_home);
    }
}