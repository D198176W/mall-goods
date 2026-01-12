package com.cx.mall.user.service;

import com.cx.mall.user.entity.UserInfo;

//public interface IUserLoginLogService extends IBaseService<UserLoginLog> {
//}
public interface IUserLoginLogService {
    /**
     * 用户登录
     * @param username
     * @param password
     */
    UserInfo login(String username, String password) throws Exception;
}