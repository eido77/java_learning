package com.example.servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/servletAA")
public class ServletAA extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        /*
         * 请求域：取数据时和存数据时，是不是同一次请求
         * 会话域：是不是同一个会话（一般就是同一个浏览器，而且会话没过期）
         * 应用域：存完之后，应用有没有停过（重启服务器、重新部署）
         * 在这段代码里，选转发还是重定向，只影响请求域的结果。
         *
         * 【ServletBB 打印结果，每种情况的控制台输出和原因】
         * “有值”表示取到了对应的 Message，null 表示没取到（不会报错）
         *
         * 情况1：访问 servletAA（请求转发到 BB），一共 4 行
         *   请求域：requestMessage        ← ServletAA 打印
         *   请求域：requestMessage        ← 从这行起是 ServletBB 打印
         *   会话域：sessionMessage
         *   应用域：applicationMessage
         *   原因：转发全程是同一次请求，三个域的数据都在。
         *
         * 情况2：把最后的转发换成 resp.sendRedirect("servletBB"); 再访问 servletAA，一共 4 行
         *   请求域：requestMessage        ← ServletAA 打印
         *   请求域：null                  ← 从这行起是 ServletBB 打印
         *   会话域：sessionMessage
         *   应用域：applicationMessage
         *   原因：重定向让浏览器发了第二次请求，第一次请求里的数据带不过来。
         *
         * 情况3：访问过 servletAA 后，在同一浏览器地址栏直接访问 servletBB，共 3 行
         *   请求域：null
         *   会话域：sessionMessage
         *   应用域：applicationMessage
         *   原因：是新请求，但还是原来的会话。
         *
         * 情况4：访问过 servletAA 后，换浏览器访问 servletBB，共 3 行
         *   （无痕窗口、清掉 Cookie、会话超时也是这种）
         *   请求域：null
         *   会话域：null
         *   应用域：applicationMessage
         *   原因：换了新会话；应用域是所有人共用的，所以还在。
         *
         * 情况5：服务器启动后，谁都没访问过 servletAA，直接访问 servletBB，共 3 行
         *   请求域：null
         *   会话域：null
         *   应用域：null
         *   原因：还没有任何地方存过数据。
         */
        // 向请求域存放数据
        // setAttribute、getAttribute：整个应用共享数据
        req.setAttribute("request", "requestMessage");

        // 向会话域存放数据
        HttpSession session = req.getSession();
        session.setAttribute("session", "sessionMessage");

        // 向应用域存放数据
        // 拿到代表“整个 Web 应用”的 ServletContext 对象。
        ServletContext application = getServletContext();
        application.setAttribute("application", "applicationMessage");

        // 获取请求域中的数据
        String reqMessage = (String) req.getAttribute("request");
        System.out.println("请求域：" + reqMessage);

        // 请求转发
        req.getRequestDispatcher("servletBB").forward(req, resp);
    }
}
