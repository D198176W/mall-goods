package com.cx.mall.user.dao;

import com.cx.mall.user.mapper.IUserInfoMapper;
import com.cx.mall.user.mapper.impl.UserInfoMapperImpl;
import com.cx.mall.user.entity.UserInfo;
import org.junit.Test;

import java.time.LocalDateTime;

//public class UserInfoDaoTest {
//}
public class UserInfoDaoTest {
    IUserInfoMapper userInfoDao = new UserInfoMapperImpl();
    @Test
    public void insert() throws Exception {
        UserInfo userInfo = new UserInfo(6L,"tt","1","tt@qq.com","测试员","",
                LocalDateTime.now(),0);
        userInfoDao.insert(userInfo);
    }
}