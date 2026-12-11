package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/servletA")
public class ServletA extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("servletA");
        // 重定向到servletB
        /*
         * 1.相对路径写法
         *   和前端的相对路径规则一致
         * 2.绝对路径写法
         *   http://localhost:8080/
         */
//        resp.sendRedirect("servletB");
//        resp.sendRedirect("/phase05_path/servletB");

        // 请求转发到servletB
        /*
         * 1.相对路径写法
         *   和前端的相对路径规则一致
         * 2.绝对路径写法
         *   请求转发的绝对路径是不需要添加项目上下文的
         *   请求转发的 / 代表的路径是http://localhost:8080/phase05_path/
         *
         * 转发在服务器内部进行，只能转发到当前项目内部，所以转发里的 / 代表"当前项目的根"，
         * 而项目的根在网址上就是 http://localhost:8080 加上上下文路径（这里是 /phase05_path）。
         */
//        req.getRequestDispatcher("servletB").forward(req,resp);
        req.getRequestDispatcher("/servletB").forward(req,resp);
    }
}
