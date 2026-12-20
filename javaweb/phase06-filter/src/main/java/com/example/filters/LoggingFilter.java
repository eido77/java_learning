package com.example.filters;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 日志过滤器：记录请求的历史，将日志打印到控制台
 * 1.实现filter接口
 * 2.重写过滤方法
 * 3.配置过滤器  web.xml 注解
 */
/*
 * 【访问 /servlet1 时的完整执行顺序】
 *   浏览器发请求
 *     → 容器按 web.xml 找出匹配的过滤器
 *     → LoggingFilter.doFilter 前半段（chain.doFilter 之前）
 *     → chain.doFilter 放行
 *     → Servlet1.service 处理并写出响应内容
 *     → 回到 LoggingFilter.doFilter 后半段（chain.doFilter 之后）
 *     → 响应发回浏览器
 *   控制台输出顺序：
 *     loggingFilter before chain.doFilter invoked
 *     /xxx/servlet1在时间被访问了
 *     servlet1 service invoked
 *     loggingFilter after chain.doFilter invoked
 *     /xxx/servlet1资源在时间的请求耗时：N毫秒
 *
 * 【访问 aaa.html 没有日志？】
 *   原因：浏览器缓存了页面，请求没发给 Tomcat，过滤器不执行（servlet 动态生成，一般不缓存）。
 *   解决：Cmd+Shift+R（Windows 是 Ctrl+F5）强制刷新；
 *        或 F12 → Network → 勾选 Disable cache；
 *        或地址后加参数，如 aaa.html?t=1，浏览器会当作新地址重新请求。
 *   注意：日志不显示 ?t=1，因为 getRequestURI() 不含 ? 后面的参数。
 */
public class LoggingFilter implements Filter {
    // 日期格式化工具：把 Date 对象按指定格式变成人能读懂的字符串
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /*
     * 过滤请求和响应的方法
     *   1.请求到达目标资源之前，先经过该方法
     *   2.该方法有能力控制请求是否继续向后到达目标资源，
     *     也可以在该方法内直接向客户端做响应处理
     *   3.请求到达目标资源后，响应之前，还会经过该方法
     */
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        /*
         * 1.请求到达目标资源之前的功能代码
         *   判断是否登录、校验权限是否满足...
         * 2.放行代码
         * 3.响应之前，HttpServletResponse 在转换为响应报文之前的功能代码
         */
        // 请求到达目标资源之前的代码
        System.out.println("loggingFilter before chain.doFilter invoked");

        // 参数父转子
        // Filter 接口为了通用，doFilter 的参数写的是父接口 ServletRequest / ServletResponse
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // 拼接日志文本
        // 请求到达目标资源之前打印日志 yyyy-MM-dd HH:mm:ss *** 被访问了
        // 在表达式里临时转换，((HttpServletRequest) request).getRequestURI()
        String requestURI = req.getRequestURI();
        // 取得当前时间，并按 "yyyy-MM-dd HH:mm:ss" 格式变成字符串，存入 dateTime。
        String dateTime = dateFormat.format(new Date());
        String beforeLogging = requestURI + "在" + dateTime + "被访问了";
        System.out.println(beforeLogging);

        long start = System.currentTimeMillis();

        // 放行：交给链上的下一个过滤器，没有下一个了就交给目标资源（这里是 Servlet1）
        /*
         * 如果目标资源抛出异常，chain.doFilter 之后的代码不会执行，“耗时日志”就丢了。
         * 想保证日志一定输出，可以用 try-finally：
         *   long start = System.currentTimeMillis();
         *   try {
         *       chain.doFilter(request, response);
         *   } finally {
         *       long end = System.currentTimeMillis();
         *       System.out.println(requestURI + "耗时：" + (end - start) + "毫秒");
         *   }
         */
        chain.doFilter(request, response);

        long end = System.currentTimeMillis();

        // 响应之前的功能代码
        System.out.println("loggingFilter after chain.doFilter invoked");

        // 响应之前的功能代码  *** 资源 在 yyyy-MM-dd HH:mm:ss 的请求 耗时 毫秒
        String afterLogging = requestURI + "资源在" + dateTime + "的请求耗时：" + (end - start) + "毫秒";
        System.out.println(afterLogging);
    }
}
