package net.lab1024.sa.base.module.support.datamasking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * 单元测试：{@link SmartDataMaskingUtil}
 */
class SmartDataMaskingUtilTest {

    @Test
    void dataMasking_blank() {
        assertNull(SmartDataMaskingUtil.dataMasking((String) null));
        assertEquals("", SmartDataMaskingUtil.dataMasking(""));
        assertEquals("   ", SmartDataMaskingUtil.dataMasking("   "));
    }

    @Test
    void dataMasking_shortValueFullyHidden() {
        assertEquals("*", SmartDataMaskingUtil.dataMasking("a"));
        assertEquals("**", SmartDataMaskingUtil.dataMasking("ab"));
        assertEquals("***", SmartDataMaskingUtil.dataMasking("abc"));
    }

    @Test
    void dataMasking_longerValuePartiallyHidden() {
        assertEquals("a**d", SmartDataMaskingUtil.dataMasking("abcd"));
    }

    @Test
    void dataMasking_nullValueWithType() {
        assertNull(SmartDataMaskingUtil.dataMasking(null, DataMaskingTypeEnum.PHONE));
    }

    @Test
    void dataMasking_nullTypeFallsBackToDefault() {
        assertEquals("a**d", SmartDataMaskingUtil.dataMasking("abcd", null));
    }

    @Test
    void dataMasking_phone() {
        assertEquals("138****8000", SmartDataMaskingUtil.dataMasking("13800138000", DataMaskingTypeEnum.PHONE));
    }

    @Test
    void dataMasking_email() {
        assertEquals("t***@lab.net", SmartDataMaskingUtil.dataMasking("test@lab.net", DataMaskingTypeEnum.EMAIL));
    }

    @Test
    void dataMasking_annotatedObject() throws Exception {
        Person person = new Person("13800138000", "not-masked");
        SmartDataMaskingUtil.dataMasking(person);
        assertEquals("138****8000", person.getPhone());
        assertEquals("not-masked", person.getRemark());
    }

    public static class Person {
        @DataMasking
        private String phone;

        private String remark;

        public Person(String phone, String remark) {
            this.phone = phone;
            this.remark = remark;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }
    }
}
