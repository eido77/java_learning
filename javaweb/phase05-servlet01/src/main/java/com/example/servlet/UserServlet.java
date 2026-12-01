package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/*
 * servlet开发流程
 * 1.创建JavaWeb项目，同时将tomcat添加为当前项目的依赖
 * 2.重写service方法 service(HttpServletRequest req, HttpServletResponse resp)
 * 3.在service方法中定义业务处理代码
 * 4.在web.xml中配置Servlet对应的请求映射路径
 *
 * 1.servlet-api.jar 导入问题
 *   servlet-api编码的时候需要，运行的时候在服务器的环境中，由服务软件（Tomcat）提供，
 *   因此JavaWeb项目中，在打包/构建的时候，无需携带servlet-api的jar包
 * 2.Content-Type响应头的问题
 *   MIME类型响应头 媒体类型、文件类型、响应的数据类型
 *   MIME类型用于告诉客户端响应的数据是什么类型的数据，客户端以此类型来决定用什么方式解析响应体
 */
public class UserServlet extends HttpServlet {
    @Override
    /*
     * 签名：protected void service(HttpServletRequest req, HttpServletResponse resp)
     * 作用：处理发给这个 Servlet 的请求。每来一次请求，Tomcat 就调用一次，业务代码写在这里。
     * req：封装"浏览器发来的请求"，如请求方式、路径、请求头、参数、Cookie，主要用来读取。
     * resp：封装"要发给浏览器的响应"，如状态码、响应头、响应体，用来设置和写出。
     * 一个 Servlet 只有一个对象，所有请求（多线程）共用它，所以不要用成员变量保存某一次请求的数据，要用局部变量。
     */
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1.从request对象中获取请求中的任何信息（username参数）
        /*
         * 签名：String getParameter(String name)（定义在 ServletRequest 接口）。
         * 作用：按参数名取得浏览器提交的参数值。
         * name 区分大小写
         * 返回值：没有参数时返回 null；有参数但没填（如 ?username=）时返回空字符串 ""。
         * 浏览器提交时，把每个控件的 name 作为参数名、控件的值作为参数值（name=value）。
         */
        String username = req.getParameter("username");

        // 2.处理业务的代码
        /*
         * info 只是一个普通字符串，Servlet 会原样写进响应体，Tomcat 并不解析里面的标签。
         * 浏览器收到后，根据 Content-Type 响应头决定怎么处理：
         * 是 text/html，就按 HTML 解析，<h1> 才会显示成一级标题；
         * 如果是 text/plain，浏览器会把 <h1>YES</h1> 当普通文字原样显示出来。
         */
        String info = "<h1>YES</h1>";
        if ("atguigu".equals(username)) {
            info = "<h1>NO</h1>";
        }

        // 3.将要响应的数据放入response
        /*
         * 签名：void setHeader(String name, String value)（HttpServletResponse 的方法）。
         * 作用：设置一个响应头；如果该头已经存在，则覆盖旧值。
         * 参数 name：响应头的名称，如 Content-Type；参数 value：这个响应头的值。
         *     value 组成：text/html 是 MIME 类型（内容是 HTML 文本），charset=UTF-8 是字符编码。
         * 要在响应提交（开始发给浏览器）之前调用，提交之后再设置无效。
         */
        resp.setHeader("Content-Type", "text/html;charset=UTF-8");
        // setContentType 是专门设置内容类型的方法；setHeader 是通用方法，能设置任何响应头，
        /*
         * 签名：void setContentType(String type)（定义在 ServletResponse 接口）。
         * 作用：设置响应的 Content-Type（内容类型），告诉浏览器响应体是什么类型的数据。
         * 参数 type：MIME 类型，可以附带字符编码，如 "text/html;charset=UTF-8"。
         * 带上 charset 时，还会决定随后 getWriter() 得到的字符流用什么编码把字符转成字节。
         */
//        resp.setContentType("text/html;charset=UTF-8");
        // 该方法返回的是一个向响应体中打印字符串的打印流
        /*
         * 签名：PrintWriter getWriter() throws IOException（ServletResponse 接口）。
         * 作用：取得向响应体写"文本"的字符输出流，写进去的内容会发给浏览器。
         * 同一个响应里 getWriter() 和 getOutputStream()（写二进制，如图片）只能用一个。
         */
        PrintWriter writer = resp.getWriter();
        // println 会在内容后面多写一个换行符，write 只写原内容。
//        writer.println(info);
        // 把整个字符串写进响应体。
        writer.write(info);
    }
}
