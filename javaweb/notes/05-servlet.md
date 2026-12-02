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
