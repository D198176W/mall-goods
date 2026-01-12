package com.cx.mall.user.mapper.impl;

//public class UserInfoDaoImpl {
//}

import com.cx.mall.user.entity.UserInfo;
import com.cx.mall.user.mapper.IUserInfoMapper;

import java.util.List;

public class UserInfoMapperImpl implements IUserInfoMapper {
    @Override
    public void insert(UserInfo userInfo) throws Exception {
    }
//    public void insert(UserInfo userInfo) throws SQLException {
//        String sql = "INSERT INTO `user_info` VALUES (?,?,?,?,?,?,?,?)";
//        Object[] params = {
//                userInfo.getId(),
//                userInfo.getUsername(),
//                userInfo.getPassword(),
//                userInfo.getEmail(),
//                userInfo.getNickName(),
//                userInfo.getNote(),
//                userInfo.getCreateTime(),
//                userInfo.getStatus()
//        };
//        JdbcUtils.update(sql,params);
//    }
    @Override
    public void update(UserInfo userInfo) throws Exception {
    }
    @Override
    public void deleteById(Object id) throws Exception {
    }
    @Override
    public UserInfo selectById(Object id) throws Exception {
        return null;
    }
    @Override
    public UserInfo selectOne(Object... params) throws Exception {
        return null;
    }
//    public UserInfo selectOne(Object... params)throws Exception {
//        String sql = "select * from user_info where username = ? and status = 0";
//        return JdbcUtils.queryBean(sql,UserInfo.class,params);
//    }
    @Override
    public List<UserInfo> selectList(Object... params) throws Exception {
        return null;
    }

    @Override
    public void updateById(UserInfo userInfo) {

    }
}