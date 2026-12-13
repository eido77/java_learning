package com.atguigu.schedule;

import com.atguigu.schedule.dao.BaseDao;
import com.atguigu.schedule.pojo.SysUser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

public class TestBaseDao {
    private static BaseDao baseDao;

    /*
     * @BeforeAll 标注的方法会在本类所有测试方法之前、只执行一次，专门放"准备工作"，三个测试共用同一个 baseDao，不用重复创建。
     * @BeforeAll 要在所有测试之前、任何对象创建之前就执行，那时还没有对象可用，所以必须是 static。
     * 规范写法：public static void 方法名() { ... }
     *   要求：返回值是 void，没有参数，不能是 private，加 static。
     */
    @BeforeAll
    public static void initBaseDao() {
        baseDao = new BaseDao();
    }

    @Test
    public void testBaseQueryObject() {
        // 查询用户数量
        String sql = "SELECT COUNT(1) FROM sys_user";
        // baseQueryObject：查询结果集是单行单列的一个值的数据的方法
        Long count = baseDao.baseQueryObject(Long.class, sql);
        System.out.println(count);
    }

    @Test
    public void testBaseQuery() {
        String sql = "SELECT uid, username, user_pwd AS userPwd FROM sys_user";
        List<Object> sysUserList = baseDao.baseQuery(SysUser.class, sql);
        sysUserList.forEach(System.out::println);
    }

    @Test
    public void testBaseUpdate() {
        String sql = "INSERT INTO sys_schedule VALUES (DEFAULT, ?, ?, ?)";
        int rows = baseDao.baseUpdate(sql, 1, "学习java", 0);
        System.out.println(rows);
    }
}
