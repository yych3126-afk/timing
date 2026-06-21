package com.example.habitapp.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.habitapp.entity.Friend;
import java.util.List;

@Dao
public interface FriendDao {
    @Insert
    void addFriend(Friend friend);

    @Query("SELECT friendUserId FROM friend WHERE userId = :userId")
    List<Integer> getFriendIds(int userId);

    @Query("SELECT COUNT(*) FROM friend WHERE userId = :userId AND friendUserId = :friendId")
    int isFriend(int userId, int friendId);
}