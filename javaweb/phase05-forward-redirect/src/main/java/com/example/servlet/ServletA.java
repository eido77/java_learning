package com.example.servlet;

import jakarta.servlet.RequestDispatcher;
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
        /*
         * 请求转发特点
         * 1.请求转发通过HttpServletRequest对象获取请求转发器实现
         * 2.请求转发是服务器内部行为，对客户端是屏蔽的
         * 3.客户端只产生了一次请求，服务端只产生一对request和response对象
         * 4.客户端的地址栏是不变的
         * 5.服务端只产生了一对请求和响应对象,这一对请求和响应对象会继续传递给下一个资源
         * 6.全程只有一个HttpServletRequset对象,所以请求参数可以传递,请求域中的数据也可以传递
         * 7.目标资源可以是servlet动态资源，也可以是html静态资源
         * 8.目标资源可以是WEB-INF下的受保护的资源，该方式也是WEB-INF下的资源的唯一访问方式
         * 9.目标资源不可以是本项目以外的外部资源
         * 【"外部"】指当前 Web 应用之外的资源，例如其他网站，或同一个 Tomcat 里的另一个 Web 应用。
         * 转发路径只在当前应用内部解析，所以用 request.getRequestDispatcher() 时，一般没有"能转发到外部"的情况。
         *
         * 【运行顺序】浏览器访问 /servletA，控制台先输出"servletA执行了"，再输出"servletB执行了"。
         *   ServletA 自己不产生响应内容，最终响应由 ServletB 负责。
         */
        System.out.println("servletA执行了");

        // 请求转发给servletB
        // 获得请求转发器
        /*
         * 签名：RequestDispatcher getRequestDispatcher(String path)
         * 根据 path 找到目标资源，返回一个"转发器"对象。它只是做好准备，此时还没有发生转发，转发要等调用 forward()。
         * path：目标资源的路径。可以带查询字符串，如 "/servletB?name=tom"。
         * 【path 建议以 / 开头】
         * ① 以 / 开头：从当前 Web 应用的根开始算。本例的 /servletB 就是应用内映射为 /servletB 的资源，
         *    也就是 ServletB 上 @WebServlet 的值，匹配的是 URL 映射，不是类名或文件名。
         *    不要写项目名（context path），如 /myapp/servletB 是错的，容器会自动补上。
         * ② 不以 / 开头：相对"当前请求的路径"计算。当前请求是 /user/login 时，"servletB" 会被解析成 /user/servletB，
         *    当前地址一变结果就变，容易写错。
         *
         * 容器无法提供转发器时可能返回 null，此时再调用 forward() 会抛出空指针异常。
         * 它一般不检查目标是否真的存在，路径写错通常到 forward 时才表现为 404。
         */
        RequestDispatcher requestDispatcher = req.getRequestDispatcher("/servletB");
        // 让请求转发器做出转发动作
        /*
         * 签名：void forward(ServletRequest request, ServletResponse response) throws ServletException, IOException
         * 把请求在服务器内部交给目标资源（这里是 ServletB）继续处理，由目标资源生成最终响应。
         *
         * forward 之后，本方法后面的代码仍会继续执行，它不会像 return 那样结束方法。
         * forward 返回时响应已经提交并关闭，之后再往 resp 写内容不会生效，还可能抛 IllegalStateException。
         * 调用 forward 前如果响应已被刷出（提交），forward 会抛 IllegalStateException；未提交的缓冲内容会被清掉。
         */
        requestDispatcher.forward(req,resp);
    }
}
