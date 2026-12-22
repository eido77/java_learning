package com.example.listener;

import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletRequestAttributeEvent;
import jakarta.servlet.ServletRequestAttributeListener;
import jakarta.servlet.ServletRequestEvent;
import jakarta.servlet.ServletRequestListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class MyRequestListener implements ServletRequestListener, ServletRequestAttributeListener {
    // ServletRequestListener
    @Override
    public void requestDestroyed(ServletRequestEvent sre) {
        // 任何一个请求域对象的销毁，都会触发该方法的执行
        ServletRequest request = sre.getServletRequest();
        System.out.println("request" + request.hashCode() + " destoryed");
    }

    @Override
    public void requestInitialized(ServletRequestEvent sre) {
        // 任何一个请求域对象的初始化，都会触发该方法的执行
        ServletRequest request = sre.getServletRequest();
        System.out.println("request" + request.hashCode() + " initialized");
    }

    // ServletRequestAttributeListener
    @Override
    public void attributeAdded(ServletRequestAttributeEvent srae) {
        // 任何一个请求域中增加了数据，都会触发该方法的执行
        String name = srae.getName();
        Object value = srae.getValue();
        ServletRequest request = srae.getServletRequest();
        System.out.println("request" + request.hashCode() + " add:" + name + "=" + value);
    }

    @Override
    public void attributeRemoved(ServletRequestAttributeEvent srae) {
        // 任何一个请求域中删除了数据，都会触发该方法的执行
        String name = srae.getName();
        Object value = srae.getValue();
        ServletRequest request = srae.getServletRequest();
        System.out.println("request" + request.hashCode() + " remove:" + name + "=" + value);
    }

    @Override
    public void attributeReplaced(ServletRequestAttributeEvent srae) {
        // 任何一个请求域中修改了数据，都会触发该方法的执行
        String name = srae.getName();
        Object value = srae.getValue();
        ServletRequest request = srae.getServletRequest();
        Object newValue = request.getAttribute(name);
        System.out.println("request" + request.hashCode() + " change:" + name + "=" + value + " to " + newValue);
    }
}
