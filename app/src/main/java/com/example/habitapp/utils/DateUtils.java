package com.example.habitapp.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DateUtils {
    public static String getTodayStr() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return sdf.format(new Date());
    }

    public static int calcContinuousDays(List<String> dateList) {
        if (dateList == null || dateList.isEmpty()) return 0;

        int continuous = 0;
        Calendar calendar = Calendar.getInstance();
        String today = getTodayStr();

        if (!dateList.contains(today)) {
            calendar.add(Calendar.DAY_OF_MONTH, -1);
        }

        while (true) {
            String dateStr = formatCalendar(calendar);
            if (dateList.contains(dateStr)) {
                continuous++;
                calendar.add(Calendar.DAY_OF_MONTH, -1);
            } else {
                break;
            }
        }
        return continuous;
    }

    private static String formatCalendar(Calendar calendar) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return sdf.format(calendar.getTime());
    }

    public static Calendar strToCalendar(String dateStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            Date date = sdf.parse(dateStr);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            return calendar;
        } catch (Exception e) {
            e.printStackTrace();
            return Calendar.getInstance();
        }
    }
}