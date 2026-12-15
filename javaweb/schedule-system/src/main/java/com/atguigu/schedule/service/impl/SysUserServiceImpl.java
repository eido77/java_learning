package com.atguigu.schedule.service.impl;

import com.atguigu.schedule.dao.SysUserDao;
import com.atguigu.schedule.dao.impl.SysUserDaoImpl;
import com.atguigu.schedule.pojo.SysUser;
import com.atguigu.schedule.service.SysUserService;
import com.atguigu.schedule.util.Md5Util;

public class SysUserServiceImpl implements SysUserService {
    private SysUserDao sysUserDao = new SysUserDaoImpl();

    @Override
    public int regist(SysUser sysUser) {
        // 将用户的明文密码转换为密文密码
//        String userPwd = sysUser.getUserPwd();
//        String encrypt = Md5Util.encrypt(userPwd);
//        sysUser.setUserPwd(encrypt);
        sysUser.setUserPwd(Md5Util.encrypt(sysUser.getUserPwd()));

        // 调用DAO层的方法，将SysUser信息存入数据库
        return sysUserDao.addSysUser(sysUser);
    }

    @Override
    public SysUser findByUsername(String username) {
        return sysUserDao.findByUsername(username);
    }
}
