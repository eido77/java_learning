package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/servlet1")
public class Servlet1 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 接收请求中的username参数
        String username = req.getParameter("username");

        // 获得session对象
        /*
         * 签名：
         *   HttpSession getSession();
         *   HttpSession getSession(boolean create);
         * 参数：无参版本，效果等同于 getSession(true)，有就返回，没有就新建。
         *      传 false 时，有就返回，没有则返回 null，不新建。
         */
        // 取得当前请求对应的 session（会话对象）。
        HttpSession session = req.getSession();
        /*
         * session 有“最长空闲时间”：超过这段时间没有请求使用该 session 就过期，
         *   中途访问会重新计时，不是从创建起固定存活这么久。
         * Tomcat 默认 30 分钟，来自 Tomcat 自带的 conf/web.xml。
         * 可以调整。全项目统一设置写在项目的 WEB-INF/web.xml 中，单位是分钟：
         *   <session-config>
         *       <session-timeout>30</session-timeout>
         *   </session-config>
         */
        /*
         * 签名（HttpSession 接口）：void setMaxInactiveInterval(int interval);
         * 设置当前这个 session 的最长空闲时间。
         * interval：空闲时间，单位是秒；小于等于 0 表示永不超时。
         */
        session.setMaxInactiveInterval(120);
        /*
         * JSESSIONID：一个 cookie 的名字，它的值是 session 的编号（session ID）。
         * HTTP 本身不记得上一次请求，浏览器带上这个编号，服务端才能找回之前的 session。
         */
        // req.getSession() 的内部逻辑
        // 判断请求中有没有一个特殊的cookie  JSESSIONID 值 *** ***
        // 1.有
        // 根据JSESSIONID找对应的session对象
        // 1）找到了
        // 返回之前的session
        // 2）没找到
        // 创建一个新的session返回，并且向resp对象中存放一个JSESSIONID的cookie

        // 2.没有
        // 创建一个新的session返回，并且向resp对象中存放一个JSESSIONID的cookie
        // 返回这个 session 的唯一编号，通常就是浏览器中 JSESSIONID 的值。
        System.out.println(session.getId());
        // 判断这个 session 是否为新建的、客户端还没有带着它的编号回来确认过。
        System.out.println(session.isNew());

        // 将username存入session
        /*
         * 签名：void setAttribute(String name, Object value);
         * 按“名字 - 值”把数据存进当前 session，供同一会话的后续请求读取。
         * 同名会覆盖；value 为 null 时等同于 removeAttribute(name)，即删除这一项。
         */
        session.setAttribute("username", username);

        // 向客户端发送响应信息
        resp.setContentType("text/html;charset=utf-8");
        resp.getWriter().write("成功");
    }
}
