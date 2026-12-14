package com.atguigu.schedule;

import com.atguigu.schedule.util.Md5Util;
import org.junit.jupiter.api.Test;

public class TestMd5Util {
    @Test
    public void testEncrypt() {
        String encrypt = Md5Util.encrypt("123456");
        System.out.println(encrypt); // e10adc3949ba59abbe56e057f20f883e
    }
}
