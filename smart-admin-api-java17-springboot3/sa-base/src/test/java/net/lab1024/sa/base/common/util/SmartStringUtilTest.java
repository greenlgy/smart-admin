package net.lab1024.sa.base.common.util;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 单元测试：{@link SmartStringUtil}
 */
class SmartStringUtilTest {

    @Test
    void splitConvertToSet_normalAndEmpty() {
        Set<String> set = SmartStringUtil.splitConvertToSet("a,b,b,c", ",");
        assertEquals(3, set.size());
        assertTrue(set.containsAll(List.of("a", "b", "c")));

        assertTrue(SmartStringUtil.splitConvertToSet("", ",").isEmpty());
        assertTrue(SmartStringUtil.splitConvertToSet(null, ",").isEmpty());
    }

    @Test
    void splitConvertToList_normalAndEmpty() {
        assertEquals(List.of("a", "b", "c"), SmartStringUtil.splitConvertToList("a,b,c", ","));
        assertTrue(SmartStringUtil.splitConvertToList("", ",").isEmpty());
        assertTrue(SmartStringUtil.splitConvertToList(null, ",").isEmpty());
    }

    @Test
    void splitConvertToIntList_withDefaultOnParseError() {
        assertEquals(List.of(1, 2, 3), SmartStringUtil.splitConvertToIntList("1,2,3", ","));
        assertEquals(List.of(1, 0, 3), SmartStringUtil.splitConvertToIntList("1,x,3", ","));
        assertEquals(List.of(1, -1, 3), SmartStringUtil.splitConvertToIntList("1,x,3", ",", -1));
        assertTrue(SmartStringUtil.splitConvertToIntList("", ",").isEmpty());
    }

    @Test
    void splitConvertToIntSet_withDefaultOnParseError() {
        Set<Integer> set = SmartStringUtil.splitConvertToIntSet("1,2,2,x", ",", -1);
        assertEquals(Set.of(1, 2, -1), set);
        assertTrue(SmartStringUtil.splitConvertToIntSet("", ",").isEmpty());
    }

    @Test
    void splitConvertToIntArray_withDefaultOnParseError() {
        assertArrayEquals(new int[]{1, 2, 3}, SmartStringUtil.splitConvertToIntArray("1,2,3", ","));
        assertArrayEquals(new int[]{1, 0, 3}, SmartStringUtil.splitConvertToIntArray("1,x,3", ","));
        assertArrayEquals(new int[]{}, SmartStringUtil.splitConvertToIntArray("", ","));
    }

    @Test
    void splitConvertToLong() {
        assertEquals(List.of(1L, 2L, 0L), SmartStringUtil.splitConvertToLongList("1,2,x", ","));
        assertArrayEquals(new long[]{1L, 9L}, SmartStringUtil.splitConvertToLongArray("1,x", ",", 9L));
        assertTrue(SmartStringUtil.splitConvertToLongList("", ",").isEmpty());
    }

    @Test
    void splitConvertToByte() {
        assertEquals(List.of((byte) 1, (byte) 2, (byte) 0), SmartStringUtil.splitConvertToByteList("1,2,x", ","));
        assertArrayEquals(new byte[]{1, 7}, SmartStringUtil.splitConvertToByteArray("1,x", ",", (byte) 7));
        assertTrue(SmartStringUtil.splitConvertToByteList("", ",").isEmpty());
    }

    @Test
    void splitConvertToDouble() {
        assertEquals(List.of(1.5d, 0d), SmartStringUtil.splitConvertToDoubleList("1.5,x", ","));
        assertArrayEquals(new double[]{1.5d, 9d}, SmartStringUtil.splitConvertToDoubleArray("1.5,x", ",", 9d), 0.0001);
        assertTrue(SmartStringUtil.splitConvertToDoubleList("", ",").isEmpty());
    }

    @Test
    void splitConvertToFloat() {
        assertEquals(List.of(1.5f, 0f), SmartStringUtil.splitConvertToFloatList("1.5,x", ","));
        assertArrayEquals(new float[]{1.5f, 9f}, SmartStringUtil.splitConvertToFloatArray("1.5,x", ",", 9f), 0.0001f);
        assertTrue(SmartStringUtil.splitConvertToFloatList("", ",").isEmpty());
    }

    @Test
    void upperCaseFirstChar() {
        assertEquals("Hello", SmartStringUtil.upperCaseFirstChar("hello"));
        assertEquals("Hello", SmartStringUtil.upperCaseFirstChar("Hello"));
        assertEquals("", SmartStringUtil.upperCaseFirstChar(""));
        assertEquals("1abc", SmartStringUtil.upperCaseFirstChar("1abc"));
        assertEquals(null, SmartStringUtil.upperCaseFirstChar(null));
    }

    @Test
    void replace_boundaries() {
        assertEquals("a**def", SmartStringUtil.replace("abcdef", 1, 3, "*"));
        // begin > end -> unchanged
        assertEquals("abcdef", SmartStringUtil.replace("abcdef", 3, 1, "*"));
        // begin out of range -> unchanged
        assertEquals("abc", SmartStringUtil.replace("abc", 5, 6, "*"));
        // end out of range -> unchanged
        assertEquals("abc", SmartStringUtil.replace("abc", 0, 10, "*"));
        // begin == end -> no replacement
        assertEquals("abc", SmartStringUtil.replace("abc", 1, 1, "*"));
    }
}
