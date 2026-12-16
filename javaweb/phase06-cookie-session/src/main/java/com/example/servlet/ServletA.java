package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/servletA")
public class ServletA extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 创建cookie
        /*
         * Cookie 类没有无参构造器，只有 Cookie(String name, String value) 这一个构造器。
         * 一个网站可以同时给浏览器发很多个 Cookie，每调用一次 resp.addCookie，
         * 响应里就多一个 Set-Cookie 响应头，浏览器会分别保存（add 是追加）。
         * ServletA 只负责"发出"（在响应里写 Set-Cookie）；之后只要浏览器访问的网址匹配这个 Cookie 的域名和路径，
         * 就会自动带上它，和请求的是哪个 Servlet 无关。
         */
        Cookie cookie1 = new Cookie("keyA", "valueA");
        /*
         * setMaxAge(int seconds)：单位是秒。
         * 设置cookie的持久化时间（默认 -1）
         * 存活时间从"浏览器收到这次 Set-Cookie"开始算，不是从最后一次使用开始算。
         */
        cookie1.setMaxAge(60 * 5);
        /*
         * 路径规则：
         * 1）没调用 setPath 时，浏览器取"设置它的那个网址所在的目录"作为默认路径。
         * 2）调用了 setPath 时，只有路径匹配才会带上。
         * 请求 ServletA 时，keyA 路径不匹配，浏览器不带；请求 ServletB 时，keyA 和 keyB 都会带上。
         */
        cookie1.setPath("/phase06-cookie-session/servletB");
        Cookie cookie2 = new Cookie("keyB", "valueB");

        // 将cookie放入resp对象
        resp.addCookie(cookie1);
        resp.addCookie(cookie2);
    }
}
