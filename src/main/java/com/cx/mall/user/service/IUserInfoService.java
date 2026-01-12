package com.cx.mall.user.service;

import com.cx.mall.user.entity.UserInfo;

//public interface IUserInfoService {
//}
public interface IUserInfoService extends IBaseService<UserInfo>{
    UserInfo getById(Integer id);
}