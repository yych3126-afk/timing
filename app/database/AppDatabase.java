package com.example.habitapp.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.habitapp.dao.AchievementDao;
import com.example.habitapp.dao.CheckRecordDao;
import com.example.habitapp.dao.HabitDao;
import com.example.habitapp.entity.Achievement;
import com.example.habitapp.entity.CheckRecord;
import com.example.habitapp.entity.Habit;

/**
 * Room 数据库总配置类，单例模式
 */
@Database(entities = {Habit.class, CheckRecord.class, Achievement.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static final String DB_NAME = "habit_db";
    private static AppDatabase instance;

    // 暴露DAO接口
    public abstract HabitDao habitDao();
    public abstract CheckRecordDao recordDao();
    public abstract AchievementDao achievementDao();

    // 单例获取数据库实例
    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, DB_NAME)
                    .allowMainThreadQueries() // 允许主线程操作（结课项目简化，正式项目建议异步）
                    .build();
        }
        return instance;
    }
}