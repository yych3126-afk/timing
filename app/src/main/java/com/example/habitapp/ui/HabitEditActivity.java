package com.example.habitapp.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.habitapp.R;
import com.example.habitapp.database.AppDatabase;
import com.example.habitapp.entity.Habit;

public class HabitEditActivity extends AppCompatActivity {
    private EditText etName, etTarget;
    private RadioGroup rgCategory;
    private Button btnSave;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_habit_edit);

        db = AppDatabase.getInstance(this);
        initView();
        btnSave.setOnClickListener(v -> saveHabit());
    }

    private void initView() {
        etName = findViewById(R.id.et_habit_name);
        etTarget = findViewById(R.id.et_target_days);
        rgCategory = findViewById(R.id.rg_category);
        btnSave = findViewById(R.id.btn_save);
    }

    private void saveHabit() {
        String name = etName.getText().toString().trim();
        String targetStr = etTarget.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "请输入习惯名称", Toast.LENGTH_SHORT).show();
            return;
        }
        if (targetStr.isEmpty()) {
            Toast.makeText(this, "请输入目标天数", Toast.LENGTH_SHORT).show();
            return;
        }

        int targetDays = Integer.parseInt(targetStr);
        String category = "学习";
        int checkedId = rgCategory.getCheckedRadioButtonId();
        if (checkedId == R.id.rb_sport) category = "运动";
        else if (checkedId == R.id.rb_health) category = "健康";
        else if (checkedId == R.id.rb_life) category = "生活";

        Habit habit = new Habit(
                name,
                category,
                targetDays,
                "default_icon",
                1,
                System.currentTimeMillis()
        );
        db.habitDao().insertHabit(habit);

        Toast.makeText(this, "习惯创建成功", Toast.LENGTH_SHORT).show();
        finish();
    }
}