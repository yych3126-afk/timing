package com.example.habitapp.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.habitapp.R;
import com.example.habitapp.database.AppDatabase;
import com.example.habitapp.entity.User;

public class RegisterActivity extends AppCompatActivity {
    private EditText etUsername, etNickname, etPassword;
    private Button btnRegister;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        db = AppDatabase.getInstance(this);
        initView();
        btnRegister.setOnClickListener(v -> doRegister());
    }

    private void initView() {
        etUsername = findViewById(R.id.et_reg_username);
        etNickname = findViewById(R.id.et_reg_nickname);
        etPassword = findViewById(R.id.et_reg_password);
        btnRegister = findViewById(R.id.btn_register);
    }

    private void doRegister() {
        String username = etUsername.getText().toString().trim();
        String nickname = etNickname.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (username.isEmpty() || nickname.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "请填写完整信息", Toast.LENGTH_SHORT).show();
            return;
        }

        if (db.userDao().getUserByUsername(username) != null) {
            Toast.makeText(this, "该账号已被注册", Toast.LENGTH_SHORT).show();
            return;
        }

        User user = new User(username, password, nickname);
        db.userDao().register(user);
        Toast.makeText(this, "注册成功，请登录", Toast.LENGTH_SHORT).show();
        finish();
    }
}