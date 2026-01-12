package com.cx.mall.user.service;

import com.cx.mall.user.entity.UserInfo;
import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.time.LocalDateTime;

@SpringBootTest
public class UserInfoServiceTest {
    @Resource
    IUserInfoService userInfoService;
    @Test
    public void save() throws Exception {
        UserInfo userInfo = new UserInfo(7L,"yy","1","tt@qq.com","测试员","",
                LocalDateTime.now(),0);
        userInfoService.save(userInfo);
    }
    @Test
    public void getById() throws Exception {
        UserInfo userInfo = userInfoService.getById(7);
        if (userInfo==null){
            System.out.println("用户不存在");
            throw new RuntimeException();
        }
        System.out.println(userInfo.toString());
    }
}
