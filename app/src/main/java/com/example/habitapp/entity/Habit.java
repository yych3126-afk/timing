package com.example.habitapp.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "habit")
public class Habit {
    @PrimaryKey(autoGenerate = true)
    private int habitId;
    private String habitName;
    private String category;
    private int targetDays;
    private String icon;
    private int status;
    private long createTime;

    public Habit(String habitName, String category, int targetDays, String icon, int status, long createTime) {
        this.habitName = habitName;
        this.category = category;
        this.targetDays = targetDays;
        this.icon = icon;
        this.status = status;
        this.createTime = createTime;
    }

    public int getHabitId() { return habitId; }
    public void setHabitId(int habitId) { this.habitId = habitId; }
    public String getHabitName() { return habitName; }
    public void setHabitName(String habitName) { this.habitName = habitName; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int getTargetDays() { return targetDays; }
    public void setTargetDays(int targetDays) { this.targetDays = targetDays; }
    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
    public long getCreateTime() { return createTime; }
    public void setCreateTime(long createTime) { this.createTime = createTime; }
}