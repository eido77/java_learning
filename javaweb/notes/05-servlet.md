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
