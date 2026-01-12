package com.cx.mall.user.mapper;

import com.cx.mall.user.entity.UserInfo;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@SpringBootTest
@RunWith(SpringRunner.class)
public class IUserInfoMapperTest {
    @Autowired
    public IUserInfoMapper userInfoMapper; // 测试类要写成public
//    @Test
//    public void selectById(){
//        UserInfo userInfo = userInfoMapper.selectById(1);
//        System.out.println(userInfo.toString());
//    }
    //添加异常处理
@Test
public void selectById() {
    try {
        UserInfo userInfo = userInfoMapper.selectById(2);
        System.out.println(userInfo.toString());
    } catch (Exception e) {
        e.printStackTrace();
    }
}
@Test
    public void selectList(){

            UserInfo userInfo = new UserInfo();
            userInfo.setUsername("admin");
            userInfo.setPassword("123456");
            userInfo.setEmail("admin@163.com");
    try {
        userInfoMapper.insert(userInfo);
    } catch (Exception e) {

    }
}
@Test
    public void updateById(){
    UserInfo userInfo = null;
    try {
        userInfo = userInfoMapper.selectById(2);
    } catch (Exception e) {
        e.printStackTrace();
    }
    userInfo.setUsername("admin");
    userInfoMapper.updateById(userInfo);
}

}
