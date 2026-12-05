package com.example.servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/servlet2")
public class Servlet2 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ServletContext servletContext = getServletContext();

        // 获得一个指向项目部署位置下的某个文件/目录的磁盘真实路径的API
        /*
         * 签名：String getRealPath(String path)。
         * 把"项目内的虚拟路径"转换成"磁盘上的真实路径"。
         * 参数 path：写相对于项目根目录的路径（如 "/upload"）；
         * 写 "/" 对应项目根目录本身。它的作用是告诉容器"想换算哪个位置的路径"。
         * 本代码没写 /，在 Tomcat 中通常也能工作（容器会兜底补上），这是容器的宽容行为。
         * getRealPath 只做路径换算（项目部署根目录 + 给的路径），不检查这个文件或目录是否存在，也不会创建。
         */
        String path = servletContext.getRealPath("uplpad");
        System.out.println(path); // XXX/javacode/javaweb/phase05-servletConfig-servletContext/target/phase05-servletConfig-servletContext-1.0-SNAPSHOT/uplpad
        /*
         * / 是路径分隔符，a.txt 是文件名。
         * path + "/a.txt" 是字符串拼接，结果是"目录路径/a.txt"，也就是 a.txt 文件的完整路径。
         */
//        FileOutputStream fos = new FileOutputStream(path + "/a.txt");

        // 获取的项目的上下文路径（项目的访问路径）
        /*
         * 签名：String getContextPath()。
         * 返回当前项目的上下文路径（访问路径前缀）。
         * 和 getRealPath 的区别：getContextPath 是"网址上的路径"（给浏览器用），
         * getRealPath 是"磁盘上的路径"（给 Java IO 用）。
         */
        String contextPath = servletContext.getContextPath();
        System.out.println(contextPath); // /phase05_servletConfig_servletContext
    }
}
