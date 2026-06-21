package com.example.habitapp.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.habitapp.entity.Habit;

import java.util.List;

@Dao
public interface HabitDao {
    // 添加习惯
    @Insert
    void insertHabit(Habit habit);

    // 更新习惯
    @Update
    void updateHabit(Habit habit);

    // 删除习惯
    @Delete
    void deleteHabit(Habit habit);

    // 查询所有启用的习惯
    @Query("SELECT * FROM habit WHERE status = 1 ORDER BY createTime DESC")
    List<Habit> getAllHabits();

    // 根据ID查询习惯
    @Query("SELECT * FROM habit WHERE habitId = :id")
    Habit getHabitById(int id);
}