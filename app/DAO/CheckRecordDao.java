package com.example.habitapp.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.habitapp.entity.CheckRecord;

import java.util.List;

@Dao
public interface CheckRecordDao {
    // 添加打卡记录
    @Insert
    void insertRecord(CheckRecord record);

    // 查询某个习惯的所有打卡记录
    @Query("SELECT * FROM check_record WHERE habitId = :habitId ORDER BY checkDate DESC")
    List<CheckRecord> getRecordsByHabit(int habitId);

    // 查询某天某个习惯是否已打卡
    @Query("SELECT COUNT(*) FROM check_record WHERE habitId = :habitId AND checkDate = :date")
    int isCheckedToday(int habitId, String date);

    // 查询所有打卡日期（用于日历标记）
    @Query("SELECT DISTINCT checkDate FROM check_record")
    List<String> getAllCheckDates();

    // 查询总打卡次数
    @Query("SELECT COUNT(*) FROM check_record")
    int getTotalCheckCount();
}