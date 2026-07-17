package net.lab1024.sa.base.common.util;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 单元测试：{@link SmartLocalDateUtil}
 */
class SmartLocalDateUtilTest {

    @Test
    void formatLocalDateTime() {
        LocalDateTime time = LocalDateTime.of(2021, 10, 15, 10, 15, 0);
        assertEquals("2021-10-15 10:15:00", SmartLocalDateUtil.format(time, SmartDateFormatterEnum.YMD_HMS));
        assertEquals("2021-10-15 10:15", SmartLocalDateUtil.format(time, SmartDateFormatterEnum.YMD_HM));
    }

    @Test
    void formatLocalDate() {
        LocalDate date = LocalDate.of(2021, 10, 15);
        assertEquals("2021-10-15", SmartLocalDateUtil.format(date, SmartDateFormatterEnum.YMD));
        assertEquals("2021-10", SmartLocalDateUtil.format(date, SmartDateFormatterEnum.YM));
    }

    @Test
    void parse() {
        assertEquals(LocalDateTime.of(2021, 10, 15, 10, 10, 0),
                SmartLocalDateUtil.parse("2021-10-15 10:10:00", SmartDateFormatterEnum.YMD_HMS));
        assertEquals(LocalDate.of(2021, 10, 15),
                SmartLocalDateUtil.parseDate("2021-10-15", SmartDateFormatterEnum.YMD));
    }

    @Test
    void getTimestamp() {
        LocalDateTime time = LocalDateTime.of(2021, 10, 15, 10, 10, 0);
        long expected = time.toInstant(ZoneOffset.ofHours(8)).toEpochMilli();
        assertEquals(expected, SmartLocalDateUtil.getTimestamp(time));
    }

    @Test
    void nowSecond() {
        long expected = System.currentTimeMillis() / 1000;
        long actual = SmartLocalDateUtil.nowSecond();
        assertTrue(Math.abs(actual - expected) <= 2);
    }

    @Test
    void formatToChineseWeek() {
        // 2021-10-15 is a Friday
        LocalDate friday = LocalDate.of(2021, 10, 15);
        assertEquals("星期五", SmartLocalDateUtil.formatToChineseWeek(friday));
        assertEquals("周五", SmartLocalDateUtil.formatToChineseWeekZhou(friday));
    }
}
