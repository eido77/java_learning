package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/*
 * @WebServlet
 * 声明"这个类是 Servlet，请求哪个路径时交给它处理"，Tomcat 启动时会扫描并自动注册。
 * 相当于 <servlet> 和 <servlet-mapping> 两个标签合起来：
 * 被标注的类本身 ↔ servlet-class；name ↔ servlet-name；urlPatterns / value ↔ url-pattern。
 * 要避免的是"重复配置"，具体有两种情况：
 * ① 同一个路径（url-pattern）不能映射给两个不同的 Servlet，否则冲突，通常启动时报错。
 * ② 同一个 Servlet 不要既写注解又在 web.xml 里配：两边都配时路径可能叠加或互相覆盖，容易混乱
 *
 * 【常见属性】括号里"名字 = 值"的部分，在 Java 里叫注解的属性（元素）：
 *   name            Servlet 名字，默认类全名，对应 <servlet-name>
 *   urlPatterns     映射路径，类型是 String 数组，对应 <url-pattern>
 *   value           和 urlPatterns 作用相同
 *   loadOnStartup   创建时机，对应 <load-on-startup>；默认 -1 表示第一次请求时才创建，
 *                   0 或正数表示 Tomcat 启动时就创建，数字越小越先创建
 *   initParams      初始化参数，写法 initParams = {@WebInitParam(name = "k", value = "v")}，对应 <init-param>
 *   asyncSupported  是否支持异步处理，默认 false，对应 <async-supported>
 *
 * 只写路径时用 value 可以省略 "value="，即 @WebServlet("/s1")
 * value 和 urlPatterns两者不能同时写，但至少要写其中一个
 */
//@WebServlet("/s1")
public class Servlet1 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("servlet1执行了");
    }
}
