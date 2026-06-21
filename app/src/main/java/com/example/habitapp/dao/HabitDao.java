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
    @Insert
    void insertHabit(Habit habit);

    @Update
    void updateHabit(Habit habit);

    @Delete
    void deleteHabit(Habit habit);

    @Query("SELECT * FROM habit WHERE status = 1 ORDER BY createTime DESC")
    List<Habit> getAllHabits();

    @Query("SELECT * FROM habit WHERE habitId = :id")
    Habit getHabitById(int id);
}