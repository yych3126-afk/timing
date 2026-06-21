package com.example.habitapp.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * 习惯实体类，对应数据库 habit 表
 */
@Entity(tableName = "habit")
public class Habit {
    @PrimaryKey(autoGenerate = true)
    private int habitId;          // 习惯ID（主键）
    private String habitName;     // 习惯名称
    private String category;      // 分类：学习/运动/健康/生活
    private int targetDays;       // 目标打卡天数
    private String icon;          // 习惯图标（资源名）
    private int status;           // 状态：1-启用 0-暂停
    private long createTime;      // 创建时间戳

    // 构造方法
    public Habit(String habitName, String category, int targetDays, String icon, int status, long createTime) {
        this.habitName = habitName;
        this.category = category;
        this.targetDays = targetDays;
        this.icon = icon;
        this.status = status;
        this.createTime = createTime;
    }

    // Getter 和 Setter 方法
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