package com.example.habitapp.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.habitapp.entity.User;
import java.util.List;

@Dao
public interface UserDao {
    @Insert
    void register(User user);

    @Query("SELECT * FROM user WHERE username = :username AND password = :password")
    User login(String username, String password);

    @Query("SELECT * FROM user WHERE userId = :userId")
    User getUserById(int userId);

    @Query("SELECT * FROM user WHERE username = :username")
    User getUserByUsername(String username);

    @Query("SELECT * FROM user WHERE userId != :currentUserId")
    List<User> getAllOtherUsers(int currentUserId);
}