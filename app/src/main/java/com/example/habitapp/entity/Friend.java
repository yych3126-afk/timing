package com.example.habitapp.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "friend")
public class Friend {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int userId;
    private int friendUserId;

    public Friend(int userId, int friendUserId) {
        this.userId = userId;
        this.friendUserId = friendUserId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getFriendUserId() { return friendUserId; }
    public void setFriendUserId(int friendUserId) { this.friendUserId = friendUserId; }
}