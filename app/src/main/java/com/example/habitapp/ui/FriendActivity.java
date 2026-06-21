package com.example.habitapp.ui;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.habitapp.R;
import com.example.habitapp.adapter.FriendAdapter;
import com.example.habitapp.database.AppDatabase;
import com.example.habitapp.entity.Friend;
import com.example.habitapp.entity.User;

import java.util.List;

public class FriendActivity extends AppCompatActivity {
    private RecyclerView rvFriend;
    private AppDatabase db;
    private int currentUserId;
    private FriendAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_friend);

        db = AppDatabase.getInstance(this);
        // 从本地缓存获取当前登录用户ID
        currentUserId = getSharedPreferences("app_sp", MODE_PRIVATE).getInt("userId", -1);

        rvFriend = findViewById(R.id.rv_friend);
        rvFriend.setLayoutManager(new LinearLayoutManager(this));

        loadUserList();
    }

    private void loadUserList() {
        // 查询除自己外的所有用户
        List<User> userList = db.userDao().getAllOtherUsers(currentUserId);
        adapter = new FriendAdapter(userList, currentUserId, db, friendId -> {
            // 添加好友
            Friend friend = new Friend(currentUserId, friendId);
            db.friendDao().addFriend(friend);
            Toast.makeText(this, "添加好友成功", Toast.LENGTH_SHORT).show();
            loadUserList(); // 刷新列表状态
        });
        rvFriend.setAdapter(adapter);
    }
}