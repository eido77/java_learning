package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/servlet1")
public class Servlet1 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        /*
         * 响应重定向特点
         * 1.响应重定向通过HttpServletResponse对象的sendRedirect方法实现
         * 2.响应重定向是服务端通过302响应码和路径,告诉客户端自己去找其他资源,是在服务端提示下的,客户端的行为
         * 3.客户端的地址栏是变化的
         * 4.客户端至少发送了两次请求
         * 5.服务端产生了多对请求和响应对象,且请求和响应对象不会传递给下一个资源
         * 6.全程产生了多个HttpServletRequset对象,所以请求参数不可以传递,请求域中的数据也不可以传递
         * 7.重定向可以是其他Servlet动态资源,也可以是一些静态资源以实现页面跳转
         * 8.目标资源不可以是WEB-INF下的资源
         * 9.目标资源可以是本项目以外的外部资源
         *
         * 重点：同样能够实现页面跳转，优先使用响应重定向
         * 只能用请求转发的情况：要把 request 里的参数或数据带给下一个资源（如 setAttribute 后交给页面展示），
         *   或目标是 WEB-INF 下受保护的页面。
         * 只能用重定向的情况：目标是外部网站，或需要地址栏变成新地址。
         *
         * 【整个流程：浏览器发了两次请求】
         *   (1) 浏览器 --GET /servlet1--> Servlet1，打印后调用 sendRedirect
         *   (2) 服务器 --302 + Location--> 浏览器（只有"请去别处"的指示，没有页面内容）
         *   (3) 浏览器自动 --GET /servlet2--> Servlet2
         *   按 F12 打开开发者工具的 Network，能看到 servlet1 的状态码是 302，响应头里有 Location。
         */
        // 接收用户请求
        System.out.println("servlet1执行了");

        // 响应重定向
        /*
         * 签名：void setStatus(int sc)，属于 HttpServletResponse。
         * 设置响应的 HTTP 状态码（响应第一行里的数字），告诉浏览器"这次请求结果如何"。
         * sc：状态码，如 resp.setStatus(302)；推荐用常量代替数字，HttpServletResponse.SC_FOUND 就是 302。
         *    常见：200 成功（默认）；301 永久重定向；302 临时重定向；404 找不到；500 服务器出错。
         *
         * 只设 302 不会跳转，浏览器还要从 Location 响应头里拿到目标地址，所以要配合 setHeader。
         * 要在响应提交（内容已发给浏览器）之前调用，提交之后再设置不起作用。
         */
//        resp.setStatus(302);
        /*
         * 【三种写法】
         * 1) "http://localhost:8080/servlet2"：完整网址，能用，
         *    把协议、主机、端口写死，换环境就要改；只有跳到外部网站时才必须这样写。
         * 2) "/servlet2"：以 / 开头，在重定向里表示"服务器根"，不是项目根。
         *    项目名为空时正好能用；项目名是 /demo 时会跳到 /servlet2 而不是 /demo/servlet2，出现 404。
         * 3) "servlet2"：不以 / 开头，相对当前请求地址，把最后一段 servlet1 换成 servlet2，
         *    项目名是什么都对（下面 sendRedirect 用的就是这种）；但当前地址更深时（如 /a/servlet1）会跟着变成 /a/servlet2。
         * 规范写法（同一项目内）：resp.sendRedirect(req.getContextPath() + "/servlet2");
         *    getContextPath() 返回项目名（根项目时返回空串），不写死，换部署环境也不用改。
         */
        /*
         * 签名：void setHeader(String name, String value)，属于 HttpServletResponse。
         * 设置一个响应头（响应里的"附加说明"，如 Content-Type、Location）；
         * 如果同名响应头已存在，会覆盖旧值（想追加而不是覆盖，用 addHeader）。
         * name 是头的名字（不区分大小写），value 是头的值。
         * 本例 name 写 "Location"（表示"请去这个地址"），value 写目标地址。
         */
//        resp.setHeader("Location", "http://localhost:8080/servlet2");
        // 设置响应状态码为302，同时设置Location响应头
        /*
         * 签名：void sendRedirect(String location) throws IOException，属于 HttpServletResponse。
         * 让浏览器重定向到 location，一次调用依次完成：
         *   设置状态码 302 → 设置 Location 响应头（相对路径会被补成完整网址）→ 清空还没发出的响应内容 → 提交响应。
         * location：目标地址字符串，可以是相对路径、以 / 开头的路径或完整网址。
         *
         * 响应已提交后再调用会抛 IllegalStateException，调用之后也不要再往 resp 里写内容。
         * 第二次请求由浏览器自动发出，一般按 GET 方式。
         */
        resp.sendRedirect("servlet2");
    }
}
