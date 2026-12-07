package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Map;
import java.util.Set;

@WebServlet("/servlet4")
public class Servlet4 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 获取键值对形式的参数
        // 根据参数名获取单个参数值
        /*
         * 签名：String getParameter(String name)，定义在 ServletRequest 接口中。
         * 按参数名取出一个参数的值，参数可以在 url 的 ? 后面，也可以在表单请求体里。
         * name：必须和表单控件的 name 属性（或 url 里 ?username=xx 的 username）完全一致，区分大小写。
         * 返回：参数值。没有这个参数返回 null；参数存在但内容为空（如 username=）返回 ""；同名参数有多个值时只返回第一个。
         */
        String username = req.getParameter("username");
        System.out.println(username);
        String userPwd = req.getParameter("userPwd");
        System.out.println(userPwd);

        // 根据参数名获取多个参数值
        /*
         * 签名：String[] getParameterValues(String name)。
         * 按参数名取出同名的所有值，用于 checkbox 多选等“一个名字对应多个值”的情况。
         * 没有这个参数返回 null；只有一个值时数组长度为 1。
         */
        String[] hobbies = req.getParameterValues("hobby");
        // hobbies 为 null 时 Arrays.toString 会输出 null，不会报错。
        System.out.println(Arrays.toString(hobbies));

        // 获取所有的参数名
        /*
         * 签名：Enumeration<String> getParameterNames()。
         * 取出这次请求里所有参数的名字（只有名字，没有值）。
         * 没有任何参数时是空枚举，不是 null。
         */
        Enumeration<String> parameterNames = req.getParameterNames();
        while (parameterNames.hasMoreElements()) {
            /*
             * 签名：E nextElement()，来自 Enumeration<E>；这里 E 是 String。
             * 取出下一个元素并让“指针”后移一位，类似 Iterator 的 next()。
             * 返回值：下一个参数名（String）。
             */
            String parameterName = parameterNames.nextElement();
            String[] parameterValues = req.getParameterValues(parameterName);
            if (parameterValues.length > 1) {
                System.out.println(parameterName + ":" + Arrays.toString(parameterValues));
            } else {
                System.out.println(parameterName + ":" + parameterValues[0]);
            }
        }

        // 返回所有参数的map集合  key=参数名 value=参数值
        /*
         * 签名：Map<String, String[]> getParameterMap()。
         * 一次性拿到所有参数，key 是参数名，value 是该参数的所有值。
         * 按 Servlet 规范它不可修改（对它 put 会抛 UnsupportedOperationException）；没有参数时是空 Map。
         */
        Map<String, String[]> parameterMap = req.getParameterMap();
        /*
         * 签名：Set<Map.Entry<K, V>> entrySet()，来自 java.util.Map。
         * 把 Map 里的每一对 key-value 包成一个 Map.Entry 对象放进 Set，方便用增强 for 同时拿到 key 和 value。
         * 返回：Map 内容的视图，不是拷贝。
         */
        Set<Map.Entry<String, String[]>> entries = parameterMap.entrySet();
        for (Map.Entry<String, String[]> entry : entries) {
            /*
             * 签名：K getKey()，来自 Map.Entry<K, V> 接口，这里 K 是 String。
             * 取出这一对 key-value 里的 key，也就是参数名。
             */
            String key = entry.getKey();
            /*
             * 签名：V getValue()，来自 Map.Entry<K, V> 接口，这里 V 是 String[]。
             * 取出这一对 key-value 里的 value，也就是该参数名对应的所有值。
             */
            String[] value = entry.getValue();
            if (value.length > 1) {
                System.out.println(key + ":" + Arrays.toString(value));
            } else {
                System.out.println(key + ":" + value[0]);
            }
        }

        /*
         * ① 按数据类型选 API
         *    键值对（url 后的 ?a=1，或表单 POST 请求体） → getParameter / getParameterValues / getParameterNames / getParameterMap
         *    JSON 等文本                             → getReader()
         *    文件等二进制数据                          → getInputStream()
         *
         * ② 遍历所有参数有两种写法，效果等价
         *    getParameterNames + while：Enumeration 是老接口，只给名字，还要再按名字去取值
         *    getParameterMap + entrySet + for-each：名和值一次拿到，更推荐
         *
         * 同一个请求里 getReader() 和 getInputStream() 只能调用其中一个，后调用的会抛 IllegalStateException。
         * 请求体一般只能读一次：表单 POST 调用过 getParameter 之后，请求体已被容器读走，
         * 再用 getReader 多半读到空内容，所以“参数 API”和“流 API”通常二选一。
         */
        // 获得请求体中的非键值对数据  JSON串 文件
        // 获取一个从请求体中读取字符的字符输入流
        /*
         * 签名：BufferedReader getReader() throws IOException，定义在 ServletRequest 接口中。
         * 得到读取请求体的字符流，适合请求体是文本（如 JSON 串）的情况，读取时可以用 readLine() 循环或 lines()。
         * 返回：按请求的字符编码把字节转成字符。
         */
//        BufferedReader reader = req.getReader(); // JSON串
        // 获得一个从请求体中读取二进制数据字节的输入流
        /*
         * 签名：ServletInputStream getInputStream() throws IOException，定义在 ServletRequest 接口中。
         * 得到读取请求体的字节流，适合上传的文件、图片等二进制数据。
         * 返回值用 read(byte[]) 等方法按字节读取。
         */
//        ServletInputStream inputStream = req.getInputStream(); // 文件

        /*
         * 签名：String getServletPath()，定义在 HttpServletRequest 接口中。
         * 返回请求路径中匹配到当前 Servlet 的那一段，不含项目名（context path）和 ? 后的参数。
         * 本类是 @WebServlet("/servlet4")，所以这里得到 "/servlet4"。
         */
        System.out.println(req.getServletPath());
    }
}
