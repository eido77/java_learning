package com.example.filters;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import java.io.IOException;

public class LifeCycleFilter implements Filter {
    /*
     * 1.构造    构造器     项目启动   1
     * 2.初始化  init      构造完毕   1
     * 3.过滤    doFilter  每次请求  多次
     * 4.销毁    destroy   服务关闭   1
     *
     * 这4步就是完整的生命周期，每一步容器都会按顺序执行。
     * 构造器：可以不写。
     * init 和 destroy：从 Servlet 4.0 起，在 Filter 接口里是默认方法（default），可以不重写，
     *   不重写就什么都不做；需要读配置、释放资源时才重写。
     * doFilter：接口里唯一的抽象方法，必须重写。
     */
    /*
     * 【本项目的控制台输出全流程（web.xml 里 loggingFilter 排在 lifeCycleFilter 前面）】
     *   启动：  构造 → 初始化 → yyyy-MM-dd HH:mm:ss（init-param 的值）
     *   请求：  loggingFilter before chain.doFilter invoked
     *           /xxx/servlet1在时间被访问了
     *           过滤                          ← lifeCycleFilter 的 doFilter
     *           servlet1 service invoked      ← 目标资源
     *           loggingFilter after chain.doFilter invoked
     *           /xxx/servlet1资源在时间的请求耗时：N毫秒
     *   关闭：  销毁
     *
     * 【多个过滤器的先后顺序】
     *   由 web.xml 中 filter-mapping 的书写顺序决定，写在前面的先执行。
     *   请求方向按顺序进（A → B → 资源），响应方向按相反顺序出（资源 → B → A）。
     */
    public LifeCycleFilter() {
        System.out.println("构造");
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("初始化");
        // 按参数名取出对应的参数值，找不到这个名字时返回 null，不会报错。
        // name 就是 web.xml 里 init-param 的 param-name
        System.out.println(filterConfig.getInitParameter("dateTimePattern"));
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        System.out.println("过滤");
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        System.out.println("销毁");
    }
}
