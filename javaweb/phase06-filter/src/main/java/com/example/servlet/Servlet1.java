package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

// name 是给这个 Servlet 起的“注册名”，相当于 web.xml 里的 <servlet-name>
// 不写的话，默认名字是类的全限定名 com.example.servlet.Servlet1。
@WebServlet(value = "/servlet1", name = "servlet11")
public class Servlet1 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("servlet1 service invoked");
        resp.getWriter().write("servlet1 message");
    }
}
