package com.example.listener;

import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpSessionBindingEvent;
import jakarta.servlet.http.HttpSessionBindingListener;

public class SessionBindingListener implements HttpSessionBindingListener {
    @Override
    public void valueBound(HttpSessionBindingEvent event) {
        // 当前监听器实例放入某个session中作为数据  绑定
        HttpSession session = event.getSession();
        // 获取当前监听器对象绑定到 Session 时使用的属性名称
        String name = event.getName();
        // hashCode() 输出当前监听器对象的哈希值
        System.out.println("MySessionBindingListener" + hashCode() + " binding into session" + session.hashCode() + " with name " + name);
    }

    @Override
    public void valueUnbound(HttpSessionBindingEvent event) {
        // 当前监听器实例从某个session中移除  解绑定
        HttpSession session = event.getSession();
        String name = event.getName();
        System.out.println("MySessionBindingListener" + hashCode() + " unbond outof session" + session.hashCode() + " with name " + name);
    }
}
