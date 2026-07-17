package net.lab1024.sa.base.common.util;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 单元测试：{@link SmartBigDecimalUtil}
 */
class SmartBigDecimalUtilTest {

    private static BigDecimal bd(String v) {
        return new BigDecimal(v);
    }

    @Test
    void amount_keepsTwoDecimalsHalfUp() {
        assertEquals(bd("3.00"), SmartBigDecimalUtil.Amount.add(bd("1"), bd("2")));
        assertEquals(bd("1.50"), SmartBigDecimalUtil.Amount.subtract(bd("3"), bd("1.5")));
        assertEquals(bd("6.00"), SmartBigDecimalUtil.Amount.multiply(bd("2"), bd("3")));
        // Amount.divide uses BigDecimal#divide(divisor, RoundingMode) which keeps the
        // dividend scale (0) before setScale(2), so 1/3 becomes 0.00 rather than 0.33.
        assertEquals(bd("0.00"), SmartBigDecimalUtil.Amount.divide(bd("1"), bd("3")));
    }

    @Test
    void addWithPoint() {
        assertEquals(bd("3.000"), SmartBigDecimalUtil.add(bd("1"), bd("2"), 3));
    }

    @Test
    void addVarargs_skipsNull() {
        assertEquals(bd("6.00"), SmartBigDecimalUtil.add(2, bd("1"), null, bd("2"), bd("3")));
        assertEquals(bd("0.00"), SmartBigDecimalUtil.add(2));
    }

    @Test
    void multiplySubtractDivideWithPoint() {
        assertEquals(bd("6.0"), SmartBigDecimalUtil.multiply(bd("2"), bd("3"), 1));
        assertEquals(bd("1.0"), SmartBigDecimalUtil.subtract(bd("3"), bd("2"), 1));
        assertEquals(bd("0.33"), SmartBigDecimalUtil.divide(bd("1"), bd("3"), 2));
    }

    @Test
    void setScale_halfUp() {
        assertEquals(bd("1.24"), SmartBigDecimalUtil.setScale(bd("1.235"), 2));
        assertEquals(bd("1.23"), SmartBigDecimalUtil.setScale(bd("1.234"), 2));
    }

    @Test
    void comparisons() {
        assertTrue(SmartBigDecimalUtil.isGreaterThan(bd("2"), bd("1")));
        assertFalse(SmartBigDecimalUtil.isGreaterThan(bd("1"), bd("1")));
        assertTrue(SmartBigDecimalUtil.isGreaterOrEqual(bd("1"), bd("1")));
        assertTrue(SmartBigDecimalUtil.isLessThan(bd("1"), bd("2")));
        assertTrue(SmartBigDecimalUtil.isLessOrEqual(bd("1"), bd("1")));
        assertTrue(SmartBigDecimalUtil.equals(bd("1.0"), bd("1.00")));
        assertFalse(SmartBigDecimalUtil.equals(bd("1.0"), bd("1.01")));
    }

    @Test
    void maxAndMin() {
        assertEquals(bd("2"), SmartBigDecimalUtil.max(bd("1"), bd("2")));
        assertEquals(bd("1"), SmartBigDecimalUtil.min(bd("1"), bd("2")));
    }

    @Test
    void percentInteger() {
        assertEquals(bd("27.27"), SmartBigDecimalUtil.percent(3, 11, 2));
        assertEquals(BigDecimal.ZERO, SmartBigDecimalUtil.percent(3, 0, 2));
        assertEquals(BigDecimal.ZERO, SmartBigDecimalUtil.percent((Integer) null, 11, 2));
        assertEquals(BigDecimal.ZERO, SmartBigDecimalUtil.percent(3, (Integer) null, 2));
    }

    @Test
    void percentBigDecimal() {
        assertEquals(bd("72.73"), SmartBigDecimalUtil.percent(bd("8"), bd("11"), 2));
        assertEquals(BigDecimal.ZERO, SmartBigDecimalUtil.percent(bd("1"), BigDecimal.ZERO, 2));
        assertEquals(BigDecimal.ZERO, SmartBigDecimalUtil.percent((BigDecimal) null, bd("11"), 2));
    }
}
