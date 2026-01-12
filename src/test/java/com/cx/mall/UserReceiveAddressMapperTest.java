//package com.cx.mall;
//
//import com.cx.mall.dao.UserReceiveAddressMapper;
//import com.cx.mall.domain.UserReceiveAddress;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.test.context.junit4.SpringRunner;
//
//import java.util.List;
//
//@RunWith(SpringRunner.class)
//@SpringBootTest
//public class UserReceiveAddressMapperTest {
//
//    @Autowired
//    private UserReceiveAddressMapper userReceiveAddressMapper;
//
//    @Test
//    public void testSelectById() {
//        UserReceiveAddress userReceiveAddress = userReceiveAddressMapper.selectById(1L);
//
//    }
//
//    @Test
//    public void testInsert() {
//        UserReceiveAddress newAddress = new UserReceiveAddress();
//        newAddress.setUserId(1L);
//        newAddress.setName("测试收货人");
//        newAddress.setPhoneNumber("13800138000");
//        newAddress.setDefaultStatus("0");
//        newAddress.setPostCode("100000");
//        newAddress.setCity("北京市");
//        newAddress.setRegion("海淀区");
//        newAddress.setDetailAddress("测试地址");
//        UserReceiveAddress insertedAddress = userReceiveAddressMapper.selectById(newAddress.getId());
//    }
//    @Test
//    public void testUpdate() {
//        UserReceiveAddress userReceiveAddress = userReceiveAddressMapper.selectById(1L);
//        if (userReceiveAddress != null) {
//            userReceiveAddress.setDetailAddress("更新后的测试地址");
//            userReceiveAddressMapper.update(userReceiveAddress);
//            UserReceiveAddress updatedAddress = userReceiveAddressMapper.selectById(1L);
//        }
//    }
//    @Test
//    public void testDelete() {
//        userReceiveAddressMapper.deleteById(1L);
//        UserReceiveAddress deletedAddress = userReceiveAddressMapper.selectById(1L);
//    }
//    @Test
//    public void testSelectByUserId() {
//        List<UserReceiveAddress> userReceiveAddresses = userReceiveAddressMapper.selectByUserId(1L);
//    }
//}
