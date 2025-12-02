package com.lucifer.common.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import java.util.stream.IntStream;

public class SignInRewardUtils {
    // 7 天签到奖励数组（索引 0 = 星期一，索引 6 = 星期天）
    private static final int[] REWARDS = {80, 180, 90, 200, 100, 120, 230};
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");


    /**
     * 根据星期几获取签到奖励
     *
     * @param dayOfWeek 星期几 (1=星期一, 2=星期二 ... 7=星期天)
     * @return 对应的福币奖励
     */
    public static int getRewardForDay(int dayOfWeek) {
        if (dayOfWeek < 1 || dayOfWeek > 7) {
            throw new IllegalArgumentException("星期必须在 1 到 7 之间");
        }
        return REWARDS[dayOfWeek - 1]; // 星期一是索引 0，星期天是索引 6
    }

    /**
     * 获取今天的签到奖励
     */
    public static int getTodayReward() {
        int today = LocalDate.now().getDayOfWeek().getValue(); // 获取今天是星期几
        return getRewardForDay(today);
    }

    /**
     * 获取当前周的所有日期（从星期一到星期天）以字符串数组返回
     *
     * @return String[] 代表当前周的 7 天日期（格式："yyyy-MM-dd"）
     */
    public static String[] getCurrentWeekDates() {
        LocalDate today = LocalDate.now();
        // 确保从周一开始
        LocalDate firstDayOfWeek = today.with(ChronoField.DAY_OF_WEEK, 1);

        // 生成当前周的日期（周一到周日）
        return IntStream.range(0, 7)
                .mapToObj(i -> firstDayOfWeek.plusDays(i).format(FORMATTER))
                .toArray(String[]::new);
    }

    /**
     * 获取明天的奖励
     *
     * @return
     */
    public static Integer getTomorrowSignDay() {
        int today = LocalDate.now().getDayOfWeek().getValue(); // 获取今天是星期几
        today = today + 1;
        if (today > 7) {
            today = 1;
        }
        return getRewardForDay(today);
    }

    public static void main(String[] args) {
        Integer tomorrowSignDay = getTomorrowSignDay();
        System.out.println(tomorrowSignDay);
        String[] currentWeekDates = getCurrentWeekDates();
        System.out.println(currentWeekDates);
    }
}
