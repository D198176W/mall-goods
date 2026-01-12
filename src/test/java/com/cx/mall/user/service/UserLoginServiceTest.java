package com.cx.mall.user.service;

import com.cx.mall.user.entity.UserInfo;
import com.cx.mall.user.service.impl.UserLoginLogBaseServiceImpl;
import org.junit.Test;

public class UserLoginServiceTest {
    private IUserLoginLogService userLoginLogService = new UserLoginLogBaseServiceImpl();
    @Test
    public void login() throws Exception {
        UserInfo userInfo = userLoginLogService.login("test", "123456");
        System.out.println(userInfo.toString());
    }
}
