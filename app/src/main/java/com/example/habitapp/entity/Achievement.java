package com.example.habitapp.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "achievement")
public class Achievement {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private String description;
    private int isUnlocked;
    private long unlockTime;
    private int type;

    public Achievement(String name, String description, int isUnlocked, long unlockTime, int type) {
        this.name = name;
        this.description = description;
        this.isUnlocked = isUnlocked;
        this.unlockTime = unlockTime;
        this.type = type;
    }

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