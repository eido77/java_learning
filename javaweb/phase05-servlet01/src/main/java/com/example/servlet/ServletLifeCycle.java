package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/*
 * loadOnStartup：决定 Tomcat 什么时候创建并初始化这个 Servlet。
 * = 后填一个整数，-1 是默认值（Tomcat启动时不会实例化该servlet）。
 * 0 或正整数才表示启动时加载，数字越小越先加载（Tomcat在启动时，实例化该servlet的顺序，如果序号冲突了，Tomcat会自动协调启动顺序）。
 * 负数表示“启动时不创建，第一次请求才创建”（懒加载），启动快，没用的 Servlet 不占内存。
 * web.xml 标签是 <load-on-startup>，写在 <servlet> 里面，
 */
@WebServlet(value = "/servletLifeCycle",loadOnStartup = 6)
public class ServletLifeCycle extends HttpServlet {
    /*
     * servlet生命周期
     * 1.实例化                 构造器     第一次请求/服务启动  1
     * 2.初始化                 init      构造完毕           1
     * 3.接受请求，处理请求 服务   service   每次请求          多次
     * 4.销毁                   destroy   关闭服务           1
     *
     * Servlet 只有一个对象，放在堆里，所有请求线程共用它的成员变量；
     * 而 service() 里的局部变量在各线程自己的栈里，不会互相影响。
     *
     * default-servlet
     * 用于加载静态资源的servlet，默认随服务启动，默认启动序号为1
     *
     * 【控制台会依次看到什么（按本文件 println 的输出）】
     * ① 默认（不写 loadOnStartup / -1）
     *    启动 Tomcat         →  （无输出）
     *    第 1 次访问         →  构造器 → 初始化 → 服务
     *    第 2、3…次访问      →  服务
     *    关闭 Tomcat        →  destroy（前提：之前被访问过、对象已创建）
     *
     * ② 写了 loadOnStartup = 0 或正整数
     *    启动 Tomcat        →  构造器 → 初始化
     *    第 1、2、3…次访问  →  服务
     *    关闭 Tomcat        →  destroy
     */
    public ServletLifeCycle() {
        System.out.println("构造器");
    }

    @Override
    /*
     * 签名：public void init() throws ServletException
     * 对象创建（构造器执行完）后，容器调用一次，做一次性的准备工作，
     * 例如读取配置参数、建立数据库连接池、加载文件等。
     *
     * 容器真正调用的是 init(ServletConfig config)，GenericServlet 会先保存 config，再调用这个无参 init()，
     * 所以重写无参版本就行。初始化失败可以抛 ServletException，这个 Servlet 就不会开始提供服务。
     */
    public void init() throws ServletException {
        System.out.println("初始化");
    }

    @Override
    /*
     * 每来一个请求，容器就调用一次，用来处理请求并生成响应。req 装请求数据（参数、请求头等），resp 用来写响应。
     *
     * 容器先调用 public 的 service(ServletRequest, ServletResponse)，HttpServlet 再把它转成这个版本；
     * HttpServlet 默认的实现会按请求方式（GET、POST 等）分发到 doGet、doPost 等方法。
     */
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("服务");
    }

    @Override
    /*
     * 签名：public void destroy()
     * Servlet 被移出服务（Tomcat 关闭或应用卸载）时，容器调用一次，
     * 用来释放 init 里申请的资源，例如关闭连接池、停止后台线程。调用之后这个对象不再处理请求。
     */
    public void destroy() {
        System.out.println("destroy");
    }
}
