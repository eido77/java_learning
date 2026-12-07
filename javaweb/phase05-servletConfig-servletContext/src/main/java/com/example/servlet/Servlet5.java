package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/servlet5")
public class Servlet5 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 设置响应行相关的API  http/1.1 200/404/405/500/...
        /*
         * 签名：public void setStatus(int sc)（HttpServletResponse 接口中的方法）。
         * 设置响应行中的状态码，即 "HTTP/1.1 200 OK" 里的 200。
         * 参数也可以用常量，如 HttpServletResponse.SC_NOT_FOUND（值就是 404）。
         *
         * setStatus 只改状态码，不会自动生成错误页，也不会结束方法，后面的代码照常执行；
         * 不调用 setStatus 时默认就是 200（OK）。
         */
        resp.setStatus(404);

        String info = "<h1>hello world</h1>";
        // 设置响应头相关的API
        /*
         * 签名：public void setHeader(String name, String value)。
         * 设置一个响应头，格式是 name: value，例如 aaa: valueA。
         * name 不存在就新增该响应头；已存在就用新值覆盖旧值（头名不区分大小写）；想让同名头出现多次要用 addHeader。
         */
        resp.setHeader("aaa","valueA");
        resp.setHeader("Content-Type","text/html;charset=utf-8");
        /*
         * 签名：public void setContentType(String type)。
         * 设置响应体的内容类型（MIME 类型），可以同时带字符集，等同于设置 Content-Type 响应头。
         * 告诉浏览器怎么解析响应体——text/html 当作网页渲染，text/plain 当作纯文本，application/json 当作 JSON；
         *          charset=utf-8 告诉浏览器用 UTF-8 解码，同时也决定 getWriter() 返回的流用什么编码写出，避免乱码。
         * 参数格式是 "类型/子类型;charset=编码"，如 "text/html;charset=utf-8"。
         *
         * 要在 getWriter() 之前调用，之后再设置字符集对 writer 不起作用；
         * 不设置字符集时，常见默认是 ISO-8859-1，输出中文容易乱码。
         */
        resp.setContentType("text/html;charset=utf-8");
        // Content-Length 是响应体的"字节数"。
        resp.setHeader("Content-Length","1234");
        /*
         * 签名：public void setContentLength(int len)。
         * 设置响应体的长度（单位：字节），相当于设置 Content-Length 响应头。
         * 超过 int 范围（约 2GB）的长度要用 setContentLengthLong(long)；长度要和实际写出的字节数一致。
         */
        /*
         * 签名：public byte[] getBytes()。
         * 将字符串转换为字节数组（byte[]）。
         *
         * Content-Length 要的是响应体的"字节数"，不是字符数。
         * length() 获取字符数量，getBytes().length 获取字节数量，两者不一定相同。
         */
        resp.setContentLength(info.getBytes().length);

        // 设置响应体内容的API
        // 获得一个向响应体中输入文本字符输出流
        /*
         * 签名：public PrintWriter getWriter() throws IOException。
         * 获取向响应体写文本的字符输出流。
         * 输出 HTML、纯文本、JSON 等文本内容，写入的字符会按响应的字符编码转成字节再发送。
         *
         * 和 getOutputStream() 不能在同一个响应里都调用，否则抛 IllegalStateException
         */
        PrintWriter writer = resp.getWriter();
        /*
         * PrintWriter 的 write 不能直接写任意对象，print 可以。
         * 传入值为 null 的 String 时，write 会抛 NullPointerException，print 会输出文字 null。
         */
        /*
         * 签名：public void write(String s)
         * 把字符串写入响应体。
         * 写入的内容先进入缓冲区，缓冲区满或请求结束时才真正发送；多次 write 会依次追加；字符串会按响应的字符编码（这里是 utf-8）转成字节。
         */
        writer.write(info);

        // 获得一个向响应体中输入二进制信息的字节输出流
        /*
         * 签名：public ServletOutputStream getOutputStream() throws IOException。
         * 获取向响应体写字节的输出流。
         * 输出二进制内容，如图片、文件下载、PDF；写文本时也可以用，但要自己转成字节，如 info.getBytes(StandardCharsets.UTF_8)。
         *
         * 和 getWriter() 互斥，同一个响应里只能二选一，否则抛 IllegalStateException。
         */
//        ServletOutputStream outputStream = resp.getOutputStream();
    }
}
