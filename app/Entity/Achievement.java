package com.example.habitapp.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * 成就实体类
 */
@Entity(tableName = "achievement")
public class Achievement {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;          // 成就名称
    private String description;   // 解锁条件描述
    private int isUnlocked;       // 是否解锁：0-未解锁 1-已解锁
    private long unlockTime;      // 解锁时间
    private int type;             // 成就类型：1-连续打卡 2-累计打卡

    public Achievement(String name, String description, int isUnlocked, long unlockTime, int type) {
        this.name = name;
        this.description = description;
        this.isUnlocked = isUnlocked;
        this.unlockTime = unlockTime;
        this.type = type;
    }

    // Getter 和 Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getIsUnlocked() { return isUnlocked; }
    public void setIsUnlocked(int isUnlocked) { this.isUnlocked = isUnlocked; }
    public long getUnlockTime() { return unlockTime; }
    public void setUnlockTime(long unlockTime) { this.unlockTime = unlockTime; }
    public int getType() { return type; }
    public void setType(int type) { this.type = type; }
}