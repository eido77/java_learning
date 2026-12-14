package com.atguigu.schedule.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.lang.reflect.Method;

public class BaseController extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 需要判断此次请求是增？删？改？查？
        String requestURI = req.getRequestURI();
        // 按"分隔符"把一个字符串切成若干段，结果放进字符串数组返回。
        /*
         * "/schedule/add".split("/") 得到 ["", "schedule", "add"]
         * 开头多一个空字符串，是因为字符串本身以分隔符开头；
         * 末尾的空字符串会被自动丢弃。
         */
        String[] split = requestURI.split("/");
        String methodName = split[split.length - 1];
        /*
        if (methodName.equals("add")) {
            // 做增加处理
            add(req, resp);
        } else if(methodName.equals("find")) {
            // 做查询处理
            find(req, resp);
        } else if(methodName.equals("update")) {
            // 做修改处理
            update(req, resp);
        } else if(methodName.equals("remove")) {
            // 做删除处理
            remove(req, resp);
        }
         */
        // 使用反射，通过方法名获取下面的方法
        // 只在父类写一次，子类里有同名方法就能被找到，新增操作只需要在子类里加方法，不用改这里。
        Class aClass = this.getClass();
        // 获取方法
        try {
            // 把"字符串形式的方法名"变成"可以执行的方法"
            Method declaredMethod = aClass.getDeclaredMethod(methodName, HttpServletRequest.class, HttpServletResponse.class);

            // 取消 Java 的访问权限检查（常叫暴力反射）
            declaredMethod.setAccessible(true);

            // 通过反射执行代码，执行Method 代表的方法
            declaredMethod.invoke(this, req, resp);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
