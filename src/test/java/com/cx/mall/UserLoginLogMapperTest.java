//package com.cx.mall;
//
//import com.cx.mall.dao.UserLoginLogMapper;
//import com.cx.mall.domain.UserLoginLog;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.test.context.junit4.SpringRunner;
//
//import java.time.LocalDateTime;
//
//@RunWith(SpringRunner.class)
//@SpringBootTest
//public class UserLoginLogMapperTest {
//
//    @Autowired
//    private UserLoginLogMapper userLoginLogMapper;
//    @Test
//    public void testSelectById() {
//        UserLoginLog userLoginLog = userLoginLogMapper.selectById(1L);
//
//    }
//    @Test
//    public void testInsert() {
//        UserLoginLog newLog = new UserLoginLog();
//        newLog.setUserId(1L);
//        newLog.setCreateTime(LocalDateTime.now());
//        newLog.setIp("127.0.0.1");
//        userLoginLogMapper.insert(newLog);
//        UserLoginLog insertedLog = userLoginLogMapper.selectById(newLog.getId());
//
//    }
//    @Test
//    public void testUpdate() {
//        UserLoginLog userLoginLog = userLoginLogMapper.selectById(2L);
//        if (userLoginLog != null) {
//            userLoginLog.setIp("192.168.1.1");
//            userLoginLogMapper.update(userLoginLog);
//            UserLoginLog updatedLog = userLoginLogMapper.selectById(2L);
//
//        }
//    }
//    @Test
//    public void testDelete() {
//        userLoginLogMapper.deleteById(3L);
//        UserLoginLog deletedLog = userLoginLogMapper.selectById(3L);
//
//    }
//}