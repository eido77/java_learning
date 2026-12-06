package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Enumeration;

@WebServlet("/servlet3")
public class Servlet3 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 请求行是请求报文的第一行，格式为“请求方式 URI 协议版本”，例如 GET /demo/servlet3 HTTP/1.1。
        // 获取请求方式
        /*
         * 签名：String getMethod()（HttpServletRequest 接口中的方法）。
         * 获取本次 HTTP 请求的请求方式，也就是请求行里的第一个单词。
         * 返回：如 "GET"、"POST"（大写）。
         */
        System.out.println(req.getMethod());
        // 获取请求协议
        /*
         * 签名：String getScheme()（定义在 ServletRequest 接口中，HttpServletRequest 继承了它）。
         * 获取请求使用的协议名。
         * 返回：如 "http" 或 "https"（小写，不含版本号）。
         */
        System.out.println(req.getScheme());
        // 获取请求协议及版本
        /*
         * 签名：String getProtocol()（ServletRequest 接口中的方法）。
         * 获取“协议名 + 版本号”，也就是请求行的最后一部分。
         * 返回：如 "HTTP/1.1"、"HTTP/2.0"。
         */
        System.out.println(req.getProtocol());
        /*
         * URI  统一资源标识符（Uniform Resource Identifier），用于标识资源，是更广泛的概念。
         * URL  统一资源定位符（Uniform Resource Locator），是 URI 的一种，不仅标识资源，还描述资源的位置及访问方式。
         */
        // 获取请求的uri 项目内的资源路径
        /*
         * 签名：String getRequestURI()（HttpServletRequest 接口中的方法）。
         * 获取请求地址中“主机和端口之后、问号之前”的那一段路径。
         * 返回：如访问 http://localhost:8080/demo/servlet3?a=1 时得到 "/demo/servlet3"，
         *      其中包含项目名（/demo），不包含 ?a=1。
         */
        System.out.println(req.getRequestURI());
        // 获取请求的url 项目内资源的完整路径
        /*
         * 签名：StringBuffer getRequestURL()（HttpServletRequest 接口中的方法）。
         * 还原客户端请求的完整 URL：协议 + 主机 + 端口 + 路径。
         * 返回：如 "http://localhost:8080/demo/servlet3"，不包含问号后面的查询参数；需要 String 时调用 toString()。
         */
        System.out.println(req.getRequestURL());
        /*
         * 签名：int getLocalPort()（ServletRequest 接口中的方法）。
         * 获取服务器这一端接收本次请求的端口号。
         * 返回：如 Tomcat 默认的 8080。
         */
        System.out.println(req.getLocalPort());
        /*
         * 签名：int getServerPort()（ServletRequest 接口中的方法）。
         * 获取客户端请求要访问的服务器端口号，主要根据请求头 Host 中冒号后的端口得出。
         * 返回：如 8080。
         */
        System.out.println(req.getServerPort());
        /*
         * 签名：int getRemotePort()（ServletRequest 接口中的方法）。
         * 获取客户端（发请求的浏览器等软件）这一端用来连接服务器的端口号。
         * 返回：客户端系统临时分配的端口，通常是较大的数字，每次连接可能不同。
         */
        System.out.println(req.getRemotePort());

        // 头相关 key:value key:value...
        // 根据名字单独获取某个请求头
        /*
         * 签名：String getHeader(String name)（HttpServletRequest 接口中的方法）。
         * 根据请求头的名字，取出对应的值。
         * 返回：该请求头的值；请求里没有这个头时返回 null。
         * 参数：String name，要查询的请求头名字。不区分大小写。
         * 同名请求头出现多次时，只返回第一个；需要全部值时可使用 getHeaders(String name)。
         */
        String accept = req.getHeader("Accept");
        System.out.println("Accept:" + accept);

        // 获取本次请求中所有的请求头的名字
        /*
         * 签名：Enumeration<String> getHeaderNames()（HttpServletRequest 接口中的方法）。
         * 获取本次请求中所有请求头的名字（只有名字，没有值）。
         * 返回：里面装着所有请求头的名字。
         * Enumeration（枚举）是一种老式的遍历接口，作用类似迭代器 Iterator，可以逐个取出元素。
         */
        Enumeration<String> headerNames = req.getHeaderNames();
        /*
         * 签名：boolean hasMoreElements()（Enumeration<E> 接口中的方法）。
         * 判断枚举里是否还有没取出的元素。
         * 返回：true 表示还有，false 表示已经取完。
         */
        while (headerNames.hasMoreElements()) {
            /*
             * 签名：E nextElement()（Enumeration<E> 接口中的方法）。
             * 取出枚举中的下一个元素，并把“指针”往后移一位。
             * 返回：一个请求头的名字。
             * 没有元素时继续调用会抛出 NoSuchElementException，所以要先用 hasMoreElements() 判断。
             */
            String headerName = headerNames.nextElement();
            System.out.println(headerName + ":" + req.getHeader(headerName));
        }
    }
}
