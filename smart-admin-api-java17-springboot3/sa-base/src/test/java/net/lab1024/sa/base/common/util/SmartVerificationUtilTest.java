package net.lab1024.sa.base.common.util;

import org.junit.jupiter.api.Test;

import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 单元测试：{@link SmartVerificationUtil} 中的正则常量
 */
class SmartVerificationUtilTest {

    private static boolean match(String regexp, String value) {
        return Pattern.matches(regexp, value);
    }

    @Test
    void phone() {
        assertTrue(match(SmartVerificationUtil.PHONE_REGEXP, "13800138000"));
        assertFalse(match(SmartVerificationUtil.PHONE_REGEXP, "1380013800"));
        assertFalse(match(SmartVerificationUtil.PHONE_REGEXP, "abc"));
    }

    @Test
    void integer() {
        assertTrue(match(SmartVerificationUtil.INTEGER, "123"));
        assertTrue(match(SmartVerificationUtil.INTEGER, "-5"));
        assertFalse(match(SmartVerificationUtil.INTEGER, "0"));
        assertFalse(match(SmartVerificationUtil.INTEGER, "01"));
        assertFalse(match(SmartVerificationUtil.INTEGER, "abc"));
    }

    @Test
    void doubleValue() {
        assertTrue(match(SmartVerificationUtil.DOUBLE, "1.5"));
        assertFalse(match(SmartVerificationUtil.DOUBLE, "abc"));
    }

    @Test
    void email() {
        assertTrue(match(SmartVerificationUtil.EMAIL, "test@lab.net"));
        assertFalse(match(SmartVerificationUtil.EMAIL, "not-an-email"));
    }

    @Test
    void idCard() {
        assertTrue(match(SmartVerificationUtil.ID_CARD, "110101199003078515"));
        assertTrue(match(SmartVerificationUtil.ID_CARD, "11010119900307851X"));
        assertFalse(match(SmartVerificationUtil.ID_CARD, "123"));
    }

    @Test
    void yearMonth() {
        assertTrue(match(SmartVerificationUtil.YEAR_MONTH, "2019-10"));
        assertFalse(match(SmartVerificationUtil.YEAR_MONTH, "2019-13"));
    }

    @Test
    void time() {
        assertTrue(match(SmartVerificationUtil.TIME, "10:23"));
        assertFalse(match(SmartVerificationUtil.TIME, "24:00"));
    }

    @Test
    void timeSection() {
        assertTrue(match(SmartVerificationUtil.TIME_SECTION, "10:23-19:00"));
        assertFalse(match(SmartVerificationUtil.TIME_SECTION, "10:23"));
    }
}
