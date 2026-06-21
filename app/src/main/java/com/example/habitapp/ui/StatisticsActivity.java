package com.example.habitapp.ui;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.habitapp.R;
import com.example.habitapp.adapter.FullRecordAdapter;
import com.example.habitapp.database.AppDatabase;
import com.example.habitapp.entity.CheckRecord;
import com.example.habitapp.entity.Habit;
import com.example.habitapp.utils.DateUtils;
import com.prolificinteractive.materialcalendarview.CalendarDay;
import com.prolificinteractive.materialcalendarview.DayViewDecorator;
import com.prolificinteractive.materialcalendarview.DayViewFacade;
import com.prolificinteractive.materialcalendarview.MaterialCalendarView;
import com.prolificinteractive.materialcalendarview.spans.DotSpan;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class StatisticsActivity extends AppCompatActivity {
    private MaterialCalendarView calendarView;
    private TextView tvMonthCount, tvTotalCount;
    private RecyclerView rvRecord;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistics);

        db = AppDatabase.getInstance(this);
        initView();
        loadCheckData();
    }

    private void initView() {
        calendarView = findViewById(R.id.calendar_view);
        tvMonthCount = findViewById(R.id.tv_month_count);
        tvTotalCount = findViewById(R.id.tv_total_count);
        rvRecord = findViewById(R.id.rv_all_record);
        rvRecord.setLayoutManager(new LinearLayoutManager(this));
    }

    private void loadCheckData() {
        List<String> dateList = db.recordDao().getAllCheckDates();

        List<CalendarDay> days = new ArrayList<>();
        int monthCount = 0;
        Calendar currentMonth = Calendar.getInstance();

        for (String dateStr : dateList) {
            Calendar cal = DateUtils.strToCalendar(dateStr);
            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH);
            int dayOfMonth = cal.get(Calendar.DAY_OF_MONTH);
            CalendarDay day = CalendarDay.from(year, month, dayOfMonth);
            days.add(day);

            if (cal.get(Calendar.YEAR) == currentMonth.get(Calendar.YEAR)
                    && cal.get(Calendar.MONTH) == currentMonth.get(Calendar.MONTH)) {
                monthCount++;
            }
        }

        calendarView.addDecorator(new DayViewDecorator() {
            @Override
            public boolean shouldDecorate(CalendarDay day) {
                return days.contains(day);
            }

            @Override
            public void decorate(DayViewFacade view) {
                view.addSpan(new DotSpan(8, Color.parseColor("#4CAF50")));
            }
        });

        tvMonthCount.setText(String.valueOf(monthCount));
        tvTotalCount.setText(String.valueOf(dateList.size()));

        // 加载全部打卡明细
        List<CheckRecord> allRecords = new ArrayList<>();
        List<Habit> habits = db.habitDao().getAllHabits();
        for (Habit habit : habits) {
            allRecords.addAll(db.recordDao().getRecordsByHabit(habit.getHabitId()));
        }
        allRecords.sort((r1, r2) -> r2.getCheckDate().compareTo(r1.getCheckDate()));

        FullRecordAdapter adapter = new FullRecordAdapter(allRecords, db);
        rvRecord.setAdapter(adapter);
    }
}