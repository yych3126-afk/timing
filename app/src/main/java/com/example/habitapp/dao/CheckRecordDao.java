package com.example.habitapp.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.habitapp.entity.CheckRecord;
import java.util.List;

@Dao
public interface CheckRecordDao {
    @Insert
    void insertRecord(CheckRecord record);

    @Query("SELECT * FROM check_record WHERE habitId = :habitId ORDER BY checkDate DESC")
    List<CheckRecord> getRecordsByHabit(int habitId);

    @Query("SELECT COUNT(*) FROM check_record WHERE habitId = :habitId AND checkDate = :date")
    int isCheckedToday(int habitId, String date);

    @Query("SELECT DISTINCT checkDate FROM check_record")
    List<String> getAllCheckDates();

    @Query("SELECT COUNT(*) FROM check_record")
    int getTotalCheckCount();

    @Query("SELECT COUNT(*) FROM check_record WHERE habitId = :habitId")
    int getCheckCountByHabit(int habitId);
}