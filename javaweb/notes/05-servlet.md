# 第五章 Servlet

# 一 Servlet简介

## 1.1 动态资源和静态资源

> 静态资源

+ 无需在程序运行时通过代码运行生成的资源,在程序运行之前就写好的资源. 例如:html css js img ,音频文件和视频文件

> 动态资源

+ 需要在程序运行时通过代码运行生成的资源,在程序运行之前无法确定的数据,运行时动态生成,例如Servlet,Thymeleaf ... ...
+ 动态资源指的不是视图上的动画效果或者是简单的人机交互效果

> 生活举例

+ 去蛋糕店买蛋糕
    + 直接买柜台上已经做好的  : 静态资源
    + 和柜员说要求后现场制作  : 动态资源

## 1.2 Servlet简介

> Servlet  (server applet) 是运行在服务端(tomcat)的Java小程序，是sun公司提供一套定义动态资源规范; 从代码层面上来讲Servlet就是一个接口

+ 用来接收、处理客户端请求、响应给浏览器的动态资源。在整个Web应用中，Servlet主要负责接收处理请求、协同调度功能以及响应数据。我们可以把Servlet称为Web应用中的
  **控制器**

<img src="images/1681544428055.png" alt="1681544428055" style="zoom:50%;" />

+ 不是所有的JAVA类都能用于处理客户端请求,能处理客户端请求并做出响应的一套技术标准就是Servlet
+ Servlet是运行在服务端的,所以 Servlet必须在WEB项目中开发且在Tomcat这样的服务容器中运行

> 请求响应与HttpServletRequest和HttpServletResponse之间的对应关系

![1681699577344](images/1681699577344.png)

# 二 Servlet开发流程

## 2.1 目标

> 校验注册时,用户名是否被占用. 通过客户端向一个Servlet发送请求,携带username,如果用户名是'atguigu',则向客户端响应 NO,如果是其他,响应YES

## 2.2 开发过程

> 步骤1 开发一个web类型的module

> 步骤2 开发一个UserServlet
>
> 示例代码：[UserServlet.java](../phase05-servlet01/src/main/java/com/example/servlet/UserServlet.java)

> 步骤3 在web.xml为UseServlet配置请求的映射路径
>
> 示例代码：[web.xml](../phase05-servlet01/src/main/webapp/WEB-INF/web.xml)

> 步骤4 开发一个form表单,向servlet发送一个get请求并携带username参数
>
> 示例代码：[index.html](../phase05-servlet01/src/main/webapp/index.html)

<img src="images/1681547333799.png" alt="1681547333799"  />

> 映射关系图

![1681550398774](images/1681550398774.png)

# 三 Servlet注解方式配置

## 3.1 @WebServlet注解源码

## 3.2 @WebServlet注解使用

> 示例代码：[web.xml](../phase05-servlet01/src/main/webapp/WEB-INF/web.xml)
>
> 示例代码：[Servlet1.java](../phase05-servlet01/src/main/java/com/example/servlet/Servlet1.java)

# 四 Servlet生命周期

## 4.1 生命周期简介

> 什么是Servlet的生命周期

- 应用程序中的对象不仅在空间上有层次结构的关系，在时间上也会因为处于程序运行过程中的不同阶段而表现出不同状态和不同行为——这就是对象的生命周期。
- 简单的叙述生命周期，就是对象在容器中从开始创建到销毁的过程。

> Servlet容器

+ Servlet对象是Servlet容器创建的，生命周期方法都是由容器(目前我们使用的是Tomcat)调用的。这一点和我们之前所编写的代码有很大不同。在今后的学习中我们会看到，越来越多的对象交给容器或框架来创建，越来越多的方法由容器或框架来调用，开发人员要尽可能多的将精力放在业务逻辑的实现上。

> Servlet主要的生命周期执行特点

| 生命周期 | 对应方法                                                     | 执行时机        | 执行次数 |
|------|----------------------------------------------------------|-------------|------|
| 构造对象 | 构造器                                                      | 第一次请求或者容器启动 | 1    |
| 初始化  | init()                                                   | 构造完毕后       | 1    |
| 处理服务 | service(HttpServletRequest req,HttpServletResponse resp) | 每次请求        | 多次   |
| 销毁   | destory()                                                | 容器关闭        | 1    |

## 4.2 生命周期测试

> 示例代码：[ServletLifeCycle.java](../phase05-servlet01/src/main/java/com/example/servlet/ServletLifeCycle.java)

## 4.3 生命周期总结

1. 通过生命周期测试我们发现Servlet对象在容器中是单例的
2. 容器是可以处理并发的用户请求的,每个请求在容器中都会开启一个线程
3. 多个线程可能会使用相同的Servlet对象,所以在Servlet中,我们不要轻易定义一些容易经常发生修改的成员变量
4. load-on-startup中定义的正整数表示实例化顺序,如果数字重复了,容器会自行解决实例化顺序问题,但是应该避免重复
5. Tomcat容器中,已经定义了一些随系统启动实例化的servlet,我们自定义的servlet的load-on-startup尽量不要占用数字1-5

# 五 Servlet继承结构

## 5.1 Servlet 接口

> 接口及方法说明

+ Servlet 规范接口,所有的Servlet必须实现
    + public void init(ServletConfig config) throws ServletException;
        + 初始化方法,容器在构造servlet对象后,自动调用的方法,容器负责实例化一个ServletConfig对象,并在调用该方法时传入
        + ServletConfig对象可以为Servlet 提供初始化参数
    + public ServletConfig getServletConfig();
        + 获取ServletConfig对象的方法,后续可以通过该对象获取Servlet初始化参数
    + public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException;
        + 处理请求并做出响应的服务方法,每次请求产生时由容器调用
        + 容器创建一个ServletRequest对象和ServletResponse对象,容器在调用service方法时,传入这两个对象
    + public String getServletInfo();
        + 获取ServletInfo信息的方法
    + public void destroy();
        + Servlet实例在销毁之前调用的方法

## 5.2 GenericServlet 抽象类

> 源码解释

+ GenericServlet 抽象类是对Servlet接口一些固定功能的粗糙实现,以及对service方法的再次抽象声明,并定义了一些其他相关功能方法
    + private transient ServletConfig config;
        + 初始化配置对象作为属性
    + public GenericServlet() { }
        + 构造器,为了满足继承而准备
    + public void destroy() { }
        + 将抽象方法重写为普通方法，在方法内部没有任何的实现代码
        + 销毁方法的平庸实现
    + public String getInitParameter(String name)
        + 获取初始参数的快捷方法
    + public Enumeration<String> getInitParameterNames()
        + 返回所有初始化参数名的方法
    + public ServletConfig getServletConfig()
        + 获取初始Servlet初始配置对象ServletConfig的方法
    + public ServletContext getServletContext()
        + 获取上下文对象ServletContext的方法
    + public String getServletInfo()
        + 获取Servlet信息的平庸实现
    + public void init(ServletConfig config) throws ServletException()
        + 初始化方法的实现,并在此调用了init的重载方法
        + Tomcat在调用init方法时，会读取配置信息进入一个ServletConfig对象，并将该对象传入init方法
    + public void init() throws ServletException
        + 重载init方法,为了让自己定义初始化功能的方法
    + public void log(String msg)
    + public void log(String message, Throwable t)
        + 打印日志的方法及重载
    + public abstract void service(ServletRequest req, ServletResponse res) throws ServletException, IOException;
        + 服务方法再次声明
    + public String getServletName()
        + 获取ServletName的方法

## 5.3 HttpServlet 抽象类

> 源码解释

+ abstract class HttpServlet extends GenericServlet HttpServlet抽象类,除了基本的实现以外,增加了更多的基础功能
    + private static final String METHOD_DELETE = "DELETE";
    + private static final String METHOD_HEAD = "HEAD";
    + private static final String METHOD_GET = "GET";
    + private static final String METHOD_OPTIONS = "OPTIONS";
    + private static final String METHOD_POST = "POST";
    + private static final String METHOD_PUT = "PUT";
    + private static final String METHOD_TRACE = "TRACE";
        + 上述属性用于定义常见请求方式名常量值
    + public HttpServlet() {}
        + 构造器,用于处理继承
    + public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException
        + 对服务方法的实现
        + 在该方法中,将请求和响应对象转换成对应HTTP协议的HttpServletRequest HttpServletResponse对象
        + 调用重载的service方法
    + public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
        + 重载的service方法,被重写的service方法所调用
        + 在该方法中,通过请求方式判断,调用具体的do***方法完成请求的处理
    + protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    + protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    + protected void doHead(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    + protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    + protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    + protected void doOptions(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    + protected void doTrace(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
        + 对应不同请求方式的处理方法
        + 除了doOptions和doTrace方法,其他的do*** 方法都在故意响应错误信息

## 5.4 自定义Servlet

> 继承关系图解

![1682299663047](images/1682299663047.png)

+ 自定义Servlet中,必须要对处理请求的方法进行重写
    + 要么重写service方法
    + 要么重写doGet/doPost方法（推荐）
        + service方法可能做了一些处理，如果直接重写service，父类中service方法处理的功能失效
        + 如果doGet和doPost方法中代码都一样，可以让一个方法直接调用另一个方法【this.doXxx()】

# 六 ServletConfig和ServletContext

## 6.1  ServletConfig的使用

> ServletConfig是什么

+ 为Servlet提供初始配置参数的一种对象,每个Servlet都有自己独立唯一的ServletConfig对象
+ 容器会为每个Servlet实例化一个ServletConfig对象,并通过Servlet生命周期的init方法传入给Servlet作为属性

<img src="images/1682302307081.png" alt="1682302307081"  />

> ServletConfig是一个接口,定义了如下API

| 方法名                     | 作用                                                        |
|-------------------------|-----------------------------------------------------------|
| getServletName()        | 获取\<servlet-name>HelloServlet\</servlet-name>定义的Servlet名称 |
| getServletContext()     | 获取ServletContext对象                                        |
| getInitParameter()      | 获取配置Servlet时设置的『初始化参数』，根据名字获取值                            |
| getInitParameterNames() | 获取所有初始化参数名组成的Enumeration对象                                |

## 6.2 ServletContext的使用

> ServletContext是什么

+ ServletContext对象有称呼为上下文对象,或者叫应用域对象(后面统一讲解域对象)
+ 容器会为每个app创建一个独立的唯一的ServletContext对象
+ ServletContext对象为所有的Servlet所共享
+ ServletContext可以为所有的Servlet提供初始配置参数

![1682303205351](images/1682303205351.png)

相关配置与代码：

- [Servlet1.java](../phase05-servletConfig-servletContext/src/main/java/com/example/servlet/Servlet1.java)
- [web.xml](../phase05-servletConfig-servletContext/src/main/webapp/WEB-INF/web.xml)

## 6.3 ServletContext其他重要API

> 获取资源的真实路径

+ 例如我们的目标是需要获取项目中某个静态资源的路径，不是工程目录中的路径，而是**部署目录中的路径
  **；我们如果直接拷贝其在我们电脑中的完整路径的话其实是有问题的，因为如果该项目以后部署到公司服务器上的话，路径肯定是会发生改变的，所以我们需要使用代码动态获取资源的真实路径. 只要使用了servletContext动态获取资源的真实路径，
  **那么无论项目的部署路径发生什么变化，都会动态获取项目运行时候的实际路径**，所以就不会发生由于写死真实路径而导致项目部署位置改变引发的路径错误问题

> 获取项目的上下文路径

+ 项目的部署名称,也叫项目的上下文路径,在部署进入tomcat时所使用的路径,该路径是可能发生变化的,通过该API动态获取项目真实的上下文路径,可以
  **帮助我们解决一些后端页面渲染技术或者请求转发和响应重定向中的路径问题**

示例代码：[Servlet2.java](../phase05-servletConfig-servletContext/src/main/java/com/example/servlet/Servlet2.java)

> 域对象的相关API

+ 域对象: 一些用于存储数据和传递数据的对象,传递数据不同的范围,我们称之为不同的域,不同的域对象代表不同的域,共享数据的范围也不同
+ ServletContext代表应用,所以ServletContext域也叫作应用域,是webapp中最大的域,可以在本应用内实现数据的共享和传递
+ webapp中的三大域对象,分别是应用域,会话域,请求域
+ `后续我们会将三大域对象统一进行讲解和演示`,三大域对象都具有的API如下

| API                                         | 功能解释       |
|---------------------------------------------|------------|
| void setAttribute(String key,Object value); | 向域中存储/修改数据 |
| Object getAttribute(String key);            | 获得域中的数据    |
| void removeAttribute(String key);           | 移除域中的数据    |

示例代码：[Servlet1.java](../phase05-servletConfig-servletContext/src/main/java/com/example/servlet/Servlet1.java)

# 七 HttpServletRequest

## 7.1 HttpServletRequest简介

> HttpServletRequest是什么

+ HttpServletRequest是一个接口,其父接口是ServletRequest
+ HttpServletRequest是Tomcat将请求报文转换封装而来的对象,在Tomcat调用service方法时传入
+ HttpServletRequest代表客户端发来的请求,所有请求中的信息都可以通过该对象获得

![1681699577344](images/1681699577344.png)

## 7.2 HttpServletRequest常见API

> HttpServletRequest怎么用

+ 获取请求行信息相关(方式,请求的url,协议及版本)

| API                           | 功能解释            |
|-------------------------------|-----------------|
| StringBuffer getRequestURL(); | 获取客户端请求的url     |
| String getRequestURI();       | 获取客户端请求项目中的具体资源 |
| int getServerPort();          | 获取客户端发送请求时的端口   |
| int getLocalPort();           | 获取本应用在所在容器的端口   |
| int getRemotePort();          | 获取客户端程序的端口      |
| String getScheme();           | 获取请求协议          |
| String getProtocol();         | 获取请求协议及版本号      |
| String getMethod();           | 获取请求方式          |

+ 获得请求头信息相关
  | API | 功能解释 |
  | ------------------------------------- | ---------------------- |
  | String getHeader(String headerName); | 根据头名称获取请求头 |
  | Enumeration<String> getHeaderNames(); | 获取所有的请求头名字 |
  | String getContentType(); | 获取content-type请求头 |

+ 获得请求参数相关
  | API | 功能解释 |
  | ------------------------------------------------------- | ------------------------------------ |
  | String getParameter(String parameterName); | 根据请求参数名获取请求单个参数值 |
  | String[] getParameterValues(String parameterName); | 根据请求参数名获取请求多个参数值数组 |
  | Enumeration<String> getParameterNames(); | 获取所有请求参数名 |
  | Map<String, String[]> getParameterMap(); | 获取所有请求参数的键值对集合 |
  | BufferedReader getReader() throws IOException; | 获取读取请求体的字符输入流 |
  | ServletInputStream getInputStream() throws IOException; | 获取读取请求体的字节输入流 |
  | int getContentLength(); | 获得请求体长度的字节数 |

+ 其他API
  | API | 功能解释 |
  | -------------------------------------------- | --------------------------- |
  | String getServletPath(); | 获取请求的Servlet的映射路径 |
  | ServletContext getServletContext(); | 获取ServletContext对象 |
  | Cookie[] getCookies(); | 获取请求中的所有cookie |
  | HttpSession getSession(); | 获取Session对象 |
  | void setCharacterEncoding(String encoding) ; | 设置请求体字符集 |

示例代码：[Servlet3.java](../phase05-servletConfig-servletContext/src/main/java/com/example/servlet/Servlet3.java)

示例代码：[Servlet4.java](../phase05-servletConfig-servletContext/src/main/java/com/example/servlet/Servlet4.java)

示例代码：[index.html](../phase05-servletConfig-servletContext/src/main/webapp/index.html)

# 八 HttpServletResponse

## 8.1 HttpServletResponse简介

> HttpServletResponse是什么

+ HttpServletResponse是一个接口,其父接口是ServletResponse
+ HttpServletResponse是Tomcat预先创建的,在Tomcat调用service方法时传入
+ HttpServletResponse代表对客户端的响应,该对象会被转换成响应的报文发送给客户端,通过该对象我们可以设置响应信息

![1681699577344](images/1681699577344.png)

## 8.2 HttpServletResponse的常见API

> HttpServletRequest怎么用

+ 设置响应行相关

| API                        | 功能解释    |
|----------------------------|---------|
| void setStatus(int  code); | 设置响应状态码 |

+ 设置响应头相关

| API                                                    | 功能解释                              |
|--------------------------------------------------------|-----------------------------------|
| void setHeader(String headerName, String headerValue); | 设置/修改响应头键值对                       |
| void setContentType(String contentType);               | 设置content-type响应头及响应字符集(设置MIME类型) |

+ 设置响应体相关

| API                                                       | 功能解释                                |
|-----------------------------------------------------------|-------------------------------------|
| PrintWriter getWriter() throws IOException;               | 获得向响应体放入信息的字符输出流                    |
| ServletOutputStream getOutputStream() throws IOException; | 获得向响应体放入信息的字节输出流                    |
| void setContentLength(int length);                        | 设置响应体的字节长度,其实就是在设置content-length响应头 |

+ 其他API

| API                                                          | 功能解释                       |
|--------------------------------------------------------------|----------------------------|
| void sendError(int code, String message) throws IOException; | 向客户端响应错误信息的方法,需要指定响应码和响应信息 |
| void addCookie(Cookie cookie);                               | 向响应体中增加cookie              |
| void setCharacterEncoding(String encoding);                  | 设置响应体字符集                   |

> MIME类型

+ MIME类型,可以理解为文档类型,用户表示传递的数据是属于什么类型的文档
+ 浏览器可以根据MIME类型决定该用什么样的方式解析接收到的响应体数据
+ 可以这样理解: 前后端交互数据时,告诉对方发给对方的是 html/css/js/图片/声音/视频/... ...
+ tomcat/conf/web.xml中配置了常见文件的拓展名和MIMIE类型的对应关系
+ 常见的MIME类型举例如下

| 文件拓展名                       | MIME类型                 |
|-----------------------------|------------------------|
| .html                       | text/html              |
| .css                        | text/css               |
| .js                         | application/javascript |
| .png /.jpeg/.jpg/... ...    | image/jpeg             |
| .mp3/.mpe/.mpeg/ ... ...    | audio/mpeg             |
| .mp4                        | video/mp4              |
| .m1v/.m1v/.m2v/.mpe/... ... | video/mpeg             |

示例代码：[Servlet5.java](../phase05-servletConfig-servletContext/src/main/java/com/example/servlet/Servlet5.java)

# 九 请求转发和响应重定向

## 9.1 概述

> 什么是请求转发和响应重定向

+ 请求转发和响应重定向是web应用中间接访问项目资源的两种手段,也是Servlet控制页面跳转的两种手段

+ 请求转发通过HttpServletRequest实现,响应重定向通过HttpServletResponse实现

+ 请求转发生活举例: 张三找李四借钱,李四没有,李四找王五,让王五借给张三
+ 响应重定向生活举例:张三找李四借钱,李四没有,李四让张三去找王五,张三自己再去找王五借钱

## 9.2 请求转发

> 请求转发运行逻辑图

![1682321228643](images/1682321228643.png)

示例代码：

- [ServletA.java](../phase05-forward-redirect/src/main/java/com/example/servlet/ServletA.java)
- [ServletB.java](../phase05-forward-redirect/src/main/java/com/example/servlet/ServletB.java)

## 9.3 响应重定向

> 响应重定向运行逻辑图

![1682322460011](images/1682322460011.png)

示例代码：

- [Servlet1.java](../phase05-forward-redirect/src/main/java/com/example/servlet/Servlet1.java)
- [Servlet2.java](../phase05-forward-redirect/src/main/java/com/example/servlet/Servlet2.java)
