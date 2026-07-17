package net.lab1024.sa.base.common.util;

import net.lab1024.sa.base.common.enumeration.BaseEnum;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 单元测试：{@link SmartEnumUtil}
 */
class SmartEnumUtilTest {

    enum Color implements BaseEnum {
        RED(1, "红"),
        GREEN(2, "绿"),
        BLUE(3, "蓝");

        private final Integer value;
        private final String desc;

        Color(Integer value, String desc) {
            this.value = value;
            this.desc = desc;
        }

        @Override
        public Object getValue() {
            return value;
        }

        @Override
        public String getDesc() {
            return desc;
        }
    }

    static class Holder {
        Integer colorValue;
        String colorDesc;

        Holder(Integer colorValue) {
            this.colorValue = colorValue;
        }
    }

    @Test
    void checkEnum() {
        assertTrue(SmartEnumUtil.checkEnum(1, Color.class));
        assertFalse(SmartEnumUtil.checkEnum(99, Color.class));
        assertFalse(SmartEnumUtil.checkEnum(null, Color.class));
    }

    @Test
    void differenceValueList() {
        List<Object> result = SmartEnumUtil.differenceValueList(Color.class, Color.RED);
        assertEquals(2, result.size());
        assertTrue(result.contains(2));
        assertTrue(result.contains(3));
        assertFalse(result.contains(1));
    }

    @Test
    void getEnumDesc() {
        assertEquals("1：红，2：绿，3：蓝，", SmartEnumUtil.getEnumDesc(Color.class));
    }

    @Test
    void getEnumDescByValue() {
        assertEquals("红", SmartEnumUtil.getEnumDescByValue(1, Color.class));
        assertNull(SmartEnumUtil.getEnumDescByValue(99, Color.class));
        assertNull(SmartEnumUtil.getEnumDescByValue(null, Color.class));
    }

    @Test
    void getEnumDescByValueList() {
        assertEquals("红,蓝", SmartEnumUtil.getEnumDescByValueList(List.of(1, 3), Color.class));
        assertEquals("", SmartEnumUtil.getEnumDescByValueList(new ArrayList<>(), Color.class));
    }

    @Test
    void getEnumByValue() {
        assertEquals(Color.GREEN, SmartEnumUtil.getEnumByValue(2, Color.class));
        assertNull(SmartEnumUtil.getEnumByValue(99, Color.class));
        assertNull(SmartEnumUtil.getEnumByValue(null, Color.class));
    }

    @Test
    void getEnumByDesc() {
        assertEquals(Color.BLUE, SmartEnumUtil.getEnumByDesc("蓝", Color.class));
        assertNull(SmartEnumUtil.getEnumByDesc("不存在", Color.class));
    }

    @Test
    void getEnumByName() {
        assertEquals(Color.RED, SmartEnumUtil.getEnumByName("red", Color.class));
        assertEquals(Color.RED, SmartEnumUtil.getEnumByName("RED", Color.class));
        assertNull(SmartEnumUtil.getEnumByName("purple", Color.class));
    }

    @Test
    void inject() {
        List<Holder> list = new ArrayList<>();
        list.add(new Holder(1));
        list.add(new Holder(3));
        list.add(new Holder(null));

        SmartEnumUtil.inject(list, h -> h.colorValue, (h, desc) -> h.colorDesc = desc, Color.class);

        assertEquals("红", list.get(0).colorDesc);
        assertEquals("蓝", list.get(1).colorDesc);
        assertNull(list.get(2).colorDesc);
    }
}
