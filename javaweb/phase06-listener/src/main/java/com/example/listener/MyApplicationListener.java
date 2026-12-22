package com.example.listener;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextAttributeEvent;
import jakarta.servlet.ServletContextAttributeListener;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

/*
在web.xml中通过<listener>配置监听器的完整类名。
<listener>
  <listener-class>com.example.listener.MyApplicationListener</listener-class>
</listener>
两种方式都可以注册监听器，作用等价。
@WebListener本身没有定义任何属性，因此不能填写括号中的参数。
 */
@WebListener
/*
 * ServletContextListener：监听应用域的创建和销毁。
 * ServletContextAttributeListener：监听应用域中属性的增加、删除和替换。
 * 一个类可以同时监听多种事件。
 */
public class MyApplicationListener implements ServletContextListener, ServletContextAttributeListener {
    // ServletContextListener
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext application = sce.getServletContext();
        // hashCode()是Java中Object类提供的方法，所有Java对象都可以调用
        System.out.println(application.hashCode() + "应用域初始化了");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        ServletContext application = sce.getServletContext();
        System.out.println(application.hashCode() + "应用域销毁了");
    }

    // ServletContextAttributeListener
    @Override
    public void attributeAdded(ServletContextAttributeEvent event) {
        ServletContext application = event.getServletContext();
        String key = event.getName();
        Object value = event.getValue();
        System.out.println(application.hashCode() + "应用域增加了" + key + ":" + value);
    }

    @Override
    public void attributeRemoved(ServletContextAttributeEvent event) {
        ServletContext application = event.getServletContext();
        String key = event.getName();
        Object value = event.getValue();
        System.out.println(application.hashCode() + "应用域移除了" + key + ":" + value);
    }

    @Override
    public void attributeReplaced(ServletContextAttributeEvent event) {
        ServletContext application = event.getServletContext();
        String key = event.getName();
        // 获取的是旧的值
        /*
         * attributeReplaced()触发时，事件对象中的getValue()返回替换前的旧值。
         * 而application.getAttribute(key)会从当前应用域中重新读取属性。
         */
        Object value = event.getValue();
        // 获取最新的值
        Object newValue = application.getAttribute(key);
        System.out.println(application.hashCode() + "应用域修改了" + key + ":" + value + "为：" + newValue);
    }
}
