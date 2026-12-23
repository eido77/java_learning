package com.example.servlet;

import com.example.listener.MyActivationListener;
import com.example.listener.SessionBindingListener;
import jakarta.servlet.ServletContext;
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
        // 向应用域中放入数据
        ServletContext application = getServletContext();
        application.setAttribute("keyA", "valueA");

        HttpSession session = req.getSession();

        // 创建两个监听器对象，让它们成为 Session 的属性，从而触发各自对应的监听机制。
        SessionBindingListener sbl = new SessionBindingListener();
        /*
         * sbl 实现了 HttpSessionBindingListener，
         * 所以当它被绑定到 Session 时，容器会自动调用它的 valueBound() 方法。
         */
        session.setAttribute("sbl", sbl);
        session.removeAttribute("sbl");

        MyActivationListener myActivationListener = new MyActivationListener();
        session.setAttribute("myActivationListener", myActivationListener);

        // 手动销毁session
        // 使当前Session失效，其中保存的属性数据会被清除
        session.invalidate();
    }
}
