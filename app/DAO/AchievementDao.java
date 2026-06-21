package com.example.habitapp.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.habitapp.entity.Achievement;

import java.util.List;

@Dao
public interface AchievementDao {
    @Insert
    void insertAchievement(Achievement achievement);

    @Update
    void updateAchievement(Achievement achievement);

    @Query("SELECT * FROM achievement ORDER BY id ASC")
    List<Achievement> getAllAchievements();

    @Query("SELECT COUNT(*) FROM achievement WHERE isUnlocked = 1")
    int getUnlockedCount();
}