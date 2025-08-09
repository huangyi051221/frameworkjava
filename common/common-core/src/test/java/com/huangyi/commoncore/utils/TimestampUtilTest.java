package com.huangyi.commoncore.utils;

import lombok.val;
import org.junit.jupiter.api.Test;

public class TimestampUtilTest {
    @Test
    public void timeTest() {
        System.out.println("当前时间戳：" + TimestampUtil.getCurrentSeconds() + "s");
        System.out.println("当前时间戳：" + TimestampUtil.getCurrentMillis() + "ms");
        long secondsLaterMillis = TimestampUtil.getSecondsLaterMillis(60000);
        long secondsLaterSeconds= TimestampUtil.getSecondsLaterSeconds(60);
        long daysLaterMillis = TimestampUtil.getDaysLaterMillis(1);
        long daysLaterSeconds = TimestampUtil.getDaysLaterSeconds(1);
        long monthsLaterMillis = TimestampUtil.getMonthsLaterMillis(1);
        long monthsLaterSeconds = TimestampUtil.getMonthsLaterSeconds(1);
        long yearLaterMillis = TimestampUtil.getYearLaterMillis(1);
        long yearLaterSeconds = TimestampUtil.getYearLaterSeconds(1);
        long calculateDifferenceMillis = TimestampUtil.calculateDifferenceMillis(monthsLaterMillis, daysLaterMillis);
        long calculateDifferenceSeconds = TimestampUtil.calculateDifferenceSeconds(monthsLaterSeconds, daysLaterSeconds);
        System.out.println("10000ms 后的时间戳" + secondsLaterMillis + "ms" );
        System.out.println("10s 后的时间戳" + secondsLaterSeconds + "s");
        System.out.println("1 天后的时间戳" + daysLaterMillis + "ms");
        System.out.println("1 天后的时间戳" + daysLaterSeconds + "s");
        System.out.println("1 个月后的时间戳" + monthsLaterMillis + "ms");
        System.out.println("1 个月后的时间戳" + monthsLaterSeconds + "s");
        System.out.println("1 年后的时间戳" + yearLaterMillis + "ms");
        System.out.println("1 年后的时间戳" + yearLaterSeconds + "s");
        System.out.println("monthsLaterMillis - daysLaterMillis =" + calculateDifferenceMillis + " ms");
        System.out.println("monthsLaterSeconds - daysLaterSeconds =" + calculateDifferenceSeconds + "s");

    }
}
