package com.atguigu.schedule.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/*
 * urlPatterns 类型为 String[]，用于指定 URL 匹配规则。
 * "/showSchedule.html"：精确匹配访问日程首页的请求。
 * "/schedule/*"：路径匹配，拦截 /schedule/ 下的请求，例如 /schedule/add、/schedule/find。
 */
@WebFilter(urlPatterns = {"/showSchedule.html", "/schedule/*"})
public class LoginFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        // 参数父转子
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // 获得session域对象
        /*
         * getSession() 在当前请求没有 Session 时会自动创建一个新的 Session。
         * 如果只是检查用户是否已经登录，推荐使用 req.getSession(false)，避免未登录请求也创建 Session。
         */
        HttpSession session = req.getSession();

        // 从session域中获得登录的用户对象
        Object sysUser = session.getAttribute("sysUser");

        // 判断用户对象是否为空
        if (null == sysUser) {
            // 没登录 到login.html
            resp.sendRedirect(req.getContextPath() + "/login.html");
        } else {
            // 登录过 放行
            chain.doFilter(request, response);
        }
    }
}
