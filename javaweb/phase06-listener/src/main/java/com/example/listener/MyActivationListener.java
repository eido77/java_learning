package com.example.listener;

import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpSessionActivationListener;
import jakarta.servlet.http.HttpSessionEvent;

public class MyActivationListener implements HttpSessionActivationListener {
    /*
     * 钝化（Passivation）：将 Session 及其可持久化的属性保存到存储介质中，或者在分布式环境中迁移到其他节点。
     * 活化（Activation）：将之前保存的 Session 恢复到内存中。
     *
     * 【如何配置钝化活化：在web目录下,添加 META-INF下创建Context.xml】
     * 不一定必须在 META-INF 下创建 context.xml。
     * 钝化和活化是否发生，取决于 Servlet 容器的 Session 管理及持久化配置。
     * 以 Tomcat 为例：
     * 1. StandardManager 可以在正常关闭和重新启动时保存、恢复 Session。
     * 2. PersistentManager 可以配合 Store 实现更灵活的 Session 持久化。
     * context.xml 是 Tomcat 的一种 Context 配置方式，并不是所有场景都必须创建。
     */
    @Override
    public void sessionWillPassivate(HttpSessionEvent se) {
        // session 对象即将进行钝化之前执行
        HttpSession session = se.getSession();
        /*
         * getId() 获取当前 Session 的唯一标识符。
         * 这个标识符通常对应浏览器 Cookie 中的 JSESSIONID 值。
         */
        System.out.println("session with JSESSIONID " + session.getId() + " will passivate");
    }

    @Override
    public void sessionDidActivate(HttpSessionEvent se) {
        // session 活化完毕之后执行
        HttpSession session = se.getSession();
        System.out.println("session with JSESSIONID " + session.getId() + " did activate");
    }
}
