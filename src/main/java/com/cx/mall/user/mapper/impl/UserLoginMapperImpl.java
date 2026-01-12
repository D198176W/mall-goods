package com.cx.mall.user.mapper.impl;

//public class UserLoginLogDaoImpl {
//}

import com.cx.mall.user.entity.UserInfo;
import com.cx.mall.user.entity.UserLogin;
import com.cx.mall.user.mapper.IUserLoginMapper;

import java.util.List;

public class UserLoginMapperImpl implements IUserLoginMapper {
    @Override
    public void insert(UserLogin userLogin) throws Exception {
    }
//    public void insert(UserLoginLog userLoginLog) throws SQLException {
//        String sql = "INSERT INTO user_login_log VALUES(?,?,?,?)";
//        Object[] params = {
//                userLoginLog.getId(),
//                userLoginLog.getUserId(),
//                userLoginLog.getCreateTime(),
//                userLoginLog.getIp()
//        };
//        JdbcUtils.update(sql,params);
//    }

    @Override
    public void update(UserLogin userLogin) throws Exception {
    }
    @Override
    public void deleteById(Object id) throws Exception {
    }
    @Override
    public UserLogin selectById(Object id) throws Exception {
        return null;
    }
    @Override
    public UserLogin selectOne(Object... params) throws Exception {
        return null;
    }
    @Override
    public List<UserLogin> selectList(Object... params) throws Exception {
        return null;
    }

    @Override
    public void updateById(UserInfo userInfo) {

    }
}