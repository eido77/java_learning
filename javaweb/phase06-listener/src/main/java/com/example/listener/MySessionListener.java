package com.example.listener;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpSessionAttributeListener;
import jakarta.servlet.http.HttpSessionBindingEvent;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@WebListener
public class MySessionListener implements HttpSessionListener, HttpSessionAttributeListener {
    // HttpSessionListener
    @Override
    public void sessionCreated(HttpSessionEvent se) {
        // 任何一个session域对象的创建，都会触发该方法的执行
        HttpSession session = se.getSession();
        System.out.println("session" + session.hashCode() + " created");
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        // 任何一个session域对象的销毁，都会触发该方法的执行
        HttpSession session = se.getSession();
        System.out.println("session" + session.hashCode() + " destroyed");
    }

    // HttpSessionAttributeListener
    @Override
    public void attributeAdded(HttpSessionBindingEvent event) {
        // 任何一个session域中增加了数据，都会触发该方法的执行
        String name = event.getName();
        Object value = event.getValue();
        HttpSession session = event.getSession();
        System.out.println("session" + session.hashCode() + " add:" + name + "=" + value);
    }

    @Override
    public void attributeRemoved(HttpSessionBindingEvent event) {
        // 任何一个session域中移除了数据，都会触发该方法的执行
        String name = event.getName();
        Object value = event.getValue();
        HttpSession session = event.getSession();
        System.out.println("session" + session.hashCode() + " remove:" + name + "=" + value);
    }

    @Override
    public void attributeReplaced(HttpSessionBindingEvent event) {
        // 任何一个session域中修改了数据，都会触发该方法的执行
        String name = event.getName();
        Object value = event.getValue();
        HttpSession session = event.getSession();
        Object newValue = session.getAttribute(name);
        System.out.println("session" + session.hashCode() + " change:" + name + "=" + value + " to " + newValue);
    }
}
