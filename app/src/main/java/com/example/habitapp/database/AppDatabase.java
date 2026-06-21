package com.example.habitapp.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.habitapp.dao.AchievementDao;
import com.example.habitapp.dao.CheckRecordDao;
import com.example.habitapp.dao.FriendDao;
import com.example.habitapp.dao.HabitDao;
import com.example.habitapp.dao.UserDao;
import com.example.habitapp.entity.Achievement;
import com.example.habitapp.entity.CheckRecord;
import com.example.habitapp.entity.Friend;
import com.example.habitapp.entity.Habit;
import com.example.habitapp.entity.User;

@Database(entities = {Habit.class, CheckRecord.class, Achievement.class, User.class, Friend.class},
        version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static final String DB_NAME = "habit_db";
    private static AppDatabase instance;

    public abstract HabitDao habitDao();
    public abstract CheckRecordDao recordDao();
    public abstract AchievementDao achievementDao();
    public abstract UserDao userDao();
    public abstract FriendDao friendDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, DB_NAME)
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}