package com.atguigu.schedule.util;

import com.alibaba.druid.pool.DruidDataSourceFactory;

import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

public class JdbcUtil {
    // 让"同一个线程"始终拿到"同一个连接"。每个线程各有一份自己的存放空间，线程之间互不干扰
    private static ThreadLocal<Connection> threadLocal = new ThreadLocal<>();

    // DataSource 是 javax.sql 提供的"连接池/数据源"标准接口，调用它的 getConnection() 就是从池里借连接。
    private static DataSource dataSource;

    // 初始化连接池
    static {
        // 读取.properties配置文件
        Properties properties = new Properties();
        InputStream resourceAsStream = JdbcUtil.class.getClassLoader().getResourceAsStream("jdbc.properties");
        try {
            properties.load(resourceAsStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try {
            dataSource = DruidDataSourceFactory.createDataSource(properties);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // 1.向外提供连接池的方法
    public static DataSource getDataSource() {
        return dataSource;
    }

    // 2.向外提供连接的方法
    /*
     * 1) 先从 ThreadLocal 取当前线程已有的连接；
     * 2) 取不到（第一次调用）就从连接池借一个，并存进 ThreadLocal，
     *    保证同一线程后续拿到的是同一个连接；
     */
    public static Connection getConnection() {
        Connection connection = threadLocal.get();
        if (null == connection) {
            try {
                connection = dataSource.getConnection();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            threadLocal.set(connection);
        }

        return connection;
    }

    // 定义一个归还连接的方法 (解除和ThreadLocal之间的关联关系)
    public static void releaseConnection() {
        Connection connection = threadLocal.get();
        if (null != connection) {
            /*
             * Tomcat 等服务器使用线程池，线程用完不会销毁，而是被复用。
             * 如果不解绑，下一次请求恰好用到这个线程，就会拿到已经归还给连接池的旧连接，
             * 还可能造成内存泄漏。
             */
            threadLocal.remove();
            // 把连接设置回自动提交的连接
            try {
                connection.setAutoCommit(true);
                // 自动归还到连接池
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
