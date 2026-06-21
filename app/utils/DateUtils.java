package com.example.habitapp.utils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * 日期处理工具类
 */
public class DateUtils {
    // 获取今日日期字符串 yyyy-MM-dd
    public static String getTodayStr() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return sdf.format(new Date());
    }

    // 计算连续打卡天数
    public static int calcContinuousDays(List<String> dateList) {
        if (dateList == null || dateList.isEmpty()) return 0;

        int continuous = 0;
        Calendar calendar = Calendar.getInstance();
        String today = getTodayStr();

        // 先检查今天是否打卡
        if (!dateList.contains(today)) {
            // 今天没打卡，从昨天开始算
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

    // Calendar 转 yyyy-MM-dd 字符串
    private static String formatCalendar(Calendar calendar) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return sdf.format(calendar.getTime());
    }

    // 日期字符串转 Calendar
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