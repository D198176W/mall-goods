//package com.cx.mall.user.service.impl;
//
//import com.cx.mall.user.mapper.IUserInfoMapper;
//import com.cx.mall.user.mapper.impl.UserInfoMapperImpl;
//import com.cx.mall.user.entity.UserInfo;
//import com.cx.mall.user.service.IUserInfoService;
//import org.springframework.stereotype.Service;
//
//import javax.annotation.Resource;
//
////public class UserInfoBaseServiceImpl {
////}
//@Service
//public class UserInfoBaseServiceImpl extends BaseServiceImpl<UserInfoMapperImpl, UserInfo>
//        implements IUserInfoService {
//    /**
//     * 需要注入 DAO,在实例化对象时注入
//     */
//    public UserInfoBaseServiceImpl(){
//        setBaseDao(new UserInfoMapperImpl());
//    }
//    @Resource
//    IUserInfoMapper userInfoMapper;
//    @Override
//    public UserInfo getById(Integer id) {
//        try {
//            userInfoMapper.selectById(id);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return null;
//    }
//}