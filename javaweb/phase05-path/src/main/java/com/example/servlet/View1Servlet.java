package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/view1Servlet")
public class View1Servlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 请求转发给view1.html
        /*
         * 【"WEB-INF/views/view1.html" 不写 / 也能转发成功】
         *   不以 / 开头时，容器把 path 接在"当前请求所在的目录"后面。当前请求是 /view1Servlet，
         *   它所在的目录就是应用根 "/"，拼出来正好是 "/WEB-INF/views/view1.html"，和写成 / 开头的结果一样。
         *
         * 【path 建议以 / 开头】
         * ① 以 / 开头：从当前 Web 应用的根开始算。
         * ② 不以 / 开头：相对"当前请求的路径"计算。
         */
        req.getRequestDispatcher("WEB-INF/views/view1.html").forward(req,resp);
    }
}
