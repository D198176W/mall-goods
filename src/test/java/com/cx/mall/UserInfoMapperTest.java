//package com.cx.mall;
//import com.cx.mall.dao.UserInfoMapper;
//import com.cx.mall.domain.UserInfo;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.test.context.junit4.SpringRunner;
//import java.time.LocalDateTime;
//@RunWith(SpringRunner.class)
//@SpringBootTest
//public class UserInfoMapperTest {
//    @Autowired
//    private UserInfoMapper userInfoMapper;
//    @Test
//    public void testSelectById() {
//        UserInfo userInfo = userInfoMapper.selectById(2L);
//    }
//    @Test
//    public void testInsert() {
//        UserInfo newUser = new UserInfo();
//        newUser.setUsername("testUser");
//        newUser.setPassword("123456");
//        newUser.setEmail("test@example.com");
//        newUser.setNickName("测试用户");
//        newUser.setNote("测试插入数据");
//        newUser.setCreateTime(LocalDateTime.now());
//        newUser.setStatus(0);
//        UserInfo insertedUser = userInfoMapper.selectByUsername("testUser");
//    }
//    @Test
//    public void testUpdate() {
//        UserInfo userInfo = userInfoMapper.selectById(2L);
//        if (userInfo != null) {
//            userInfo.setUsername("updatedUser");
//            userInfoMapper.update(userInfo);
//            UserInfo updatedUser = userInfoMapper.selectById(2L);
//        }
//    }
//    @Test
//    public void testDelete() {
//        userInfoMapper.deleteById(4L);
//        UserInfo deletedUser = userInfoMapper.selectById(4L);
//    }
//}