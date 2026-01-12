package com.cx.mall.user.mapper;

//public interface IUserInfoDao {
//}

import com.cx.mall.user.entity.UserInfo;

public interface IUserInfoMapper extends IBaseMapper<UserInfo> {
    @Override
    UserInfo selectById(Object id) throws Exception;
}