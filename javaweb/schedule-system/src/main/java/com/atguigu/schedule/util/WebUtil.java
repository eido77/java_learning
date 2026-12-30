package com.atguigu.schedule.util;

import com.atguigu.schedule.common.Result;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.text.SimpleDateFormat;

public class WebUtil {
    // ObjectMapper 是 Jackson 提供的 JSON 处理核心类
    private static ObjectMapper objectMapper;

    // 初始化objectMapper
    static {
        objectMapper = new ObjectMapper();
        // 设置JSON和Object转换时的时间日期格式
        objectMapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
    }

    // 从请求中获取JSON串并转换为Object
    public static <T> T readJson(HttpServletRequest request, Class<T> clazz) {
        T t = null;
        BufferedReader reader = null;
        try {
            reader = request.getReader();
            // StringBuffer 用于拼接读取到的请求体内容。
            StringBuffer buffer = new StringBuffer();
            String line = null;
            while ((line = reader.readLine()) != null) {
                // append() 将每行内容追加到缓冲区，最终得到完整 JSON 字符串。
                buffer.append(line);
            }

            /*
             * readValue() 将 JSON 字符串反序列化为指定类型的 Java 对象。
             * buffer.toString()：读取到的完整 JSON 字符串。
             */
            t = objectMapper.readValue(buffer.toString(), clazz);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return t;
    }

    // 将Result对象转换成JSON串并放入响应对象
    // 专门用户向客户端响应JSON串的方法
    public static void writeJson(HttpServletResponse resp, Result<?> result) {
        // 设置响应内容类型为 JSON，并指定 UTF-8 编码
        resp.setContentType("application/json;charset=utf-8");

        try {
            String info = objectMapper.writeValueAsString(result);
            // 告诉客户端响应的是一个JSON串
            resp.getWriter().write(info);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
