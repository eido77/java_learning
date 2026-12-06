package com.example.servlet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Enumeration;

/*
 * 格式：initParams = { @WebInitParam(name = "键", value = "值"), @WebInitParam(...) }
 * 多个参数用逗号隔开，只有一个时大括号可以省略。
 * @WebInitParam 的作用：声明“一个”初始参数，等价于 web.xml 的一个 <init-param>。
 * 里面的参数：name 必填，是参数名（相当于 <param-name>）；
 *           value 必填，是参数值（相当于 <param-value>）；
 *           description 可选，只是说明文字。
 */
//@WebServlet(urlPatterns = "/servlet1", initParams = {@WebInitParam(name = "keyA", value = "valueA"), @WebInitParam(name = "keyB", value = "valueB")})
public class Servlet1 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // ServletConfig获取参数
        // 每个 Servlet 只持有一个属于自己的 ServletConfig（里面可以有任意多个参数）
        ServletConfig servletConfig = getServletConfig();

        // 根据参数名获取参数值
        /*
         * 签名：String getInitParameter(String name)
         * name：参数名，对应 <param-name> 或 @WebInitParam 的 name，区分大小写。
         * 返回值：对应的参数值（<param-value>），类型一定是 String；没有这个名字时返回 null。
         * 按名字取出本 Servlet 的某个初始参数，代替写死在代码里的值。
         */
        String keyA = servletConfig.getInitParameter("keyA");
        System.out.println("keyA = " + keyA);

        // 获取所有的初始参数的名字
        /*
         * 一次拿到本 Servlet 所有初始参数的名字；没有任何参数时返回空的 Enumeration。
         * 返回的 Enumeration<String> 可以理解为一个“只能从头向后读一遍”的名字列表。
         */
        Enumeration<String> initParameterNames = servletConfig.getInitParameterNames();

        // hasMoreElements：判断有没有下一个参数，如果有返回true，没有返回false
        /*
         * 签名：boolean hasMoreElements()，没有参数。
         * 判断后面是否还有没取出的元素，有返回 true；它只判断，不移动游标。
         */
        while (initParameterNames.hasMoreElements()) {
            // nextElement：取出下一个元素，向下移动游标
            /*
             * 签名：E nextElement()；这里 E 是 String，所以返回 String。
             * 返回当前元素，并把游标移到下一个；没有元素时抛出 NoSuchElementException。
             */
            String pname = initParameterNames.nextElement();
            System.out.println(pname + " = " + servletConfig.getInitParameter(pname));
        }

        // ServletContext获取参数
        /*
         * 返回当前 Web 应用的 ServletContext（应用级对象，整个应用只有一个，所有 Servlet、过滤器等共享），
         * 用它可以读取 context-param、在多个 Servlet 之间共享数据、获取文件的真实路径等。
         * 和 ServletConfig 的区别：ServletConfig 是每个 Servlet 各一个，ServletContext 是整个应用一个。
         */
        ServletContext servletContext1 = getServletContext();
        ServletContext servletContext2 = servletConfig.getServletContext();
        /*
         * 返回这个请求所属的 Web 应用的 ServletContext。
         * 三种方式得到的是同一个对象，所以下面两个 == 比较都应该打印 true（== 比较的是是否同一个对象）。
         */
        ServletContext servletContext3 = req.getServletContext();
        System.out.println(servletContext1 == servletContext2);
        System.out.println(servletContext2 == servletContext3);

        // 读取 web.xml 里 <context-param> 配置的 encoding，它是应用级参数，所有 Servlet 都能读到。
        String encoding = servletContext1.getInitParameter("encoding");
        System.out.println(encoding);

        /*
         * servletConfig 读的是当前 Servlet 的 <init-param>（keyA、keyB）；
         * servletContext 读的是整个应用的 <context-param>（encoding、username）。
         * “同名的方法，在不同的对象上”，调用者换成 servletContext1，数据来源就换了。
         * 另外 Enumeration 的遍历顺序不保证，输出顺序可能和 web.xml 里的书写顺序不同。
         */
        Enumeration<String> parameterNames = servletContext1.getInitParameterNames();
        while (parameterNames.hasMoreElements()) {
            String pname = parameterNames.nextElement();
            System.out.println(pname + " = " + servletContext1.getInitParameter(pname));
        }

        // 域对象的相关API
        /*
         * 放在 ServletContext 对象里（内部类似一个 Map：key 对应 value）。
         * 这个对象由 Tomcat 等容器创建，数据保存在服务器内存中，不是放在某个 Servlet 里。
         * 同一个 Web 应用里所有 Servlet 拿到的是同一个 ServletContext 对象，读的是同一份数据。
         */
        /*
         * 签名：void setAttribute(String name, Object object)。
         * 把一对数据（名字 → 值）存进域。key 不存在就新增；key 已存在就用新值覆盖旧值。
         * 参数：name 是数据的名字，之后靠它来取、来删；
         *      object 是要存的数据本身。
         */
        servletContext1.setAttribute("ka", "va");
        servletContext1.setAttribute("ka", "vaa");

        /*
         * 签名：Object getAttribute(String name)。
         * 按名字从域里取出之前 setAttribute 存入的数据；key 不存在时返回 null，不抛异常。
         * name 是要查找的 key，区分大小写。
         */
        Object ka = servletContext1.getAttribute("ka");

        /*
         * 签名：void removeAttribute(String name)。
         * 按名字把这一对数据（key 和 value）从域里整个删掉。
         * key 不存在时什么也不发生，不会报错。
         * name 是要删除的 key。
         * 把数据从域里移除，不会销毁对象本身；如果别处还有变量引用着这个对象，对象仍然存在。
         */
        servletContext1.removeAttribute("ka");
    }
}
