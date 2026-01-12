package com.cx.mall.user.service.impl;

//public class UserLoginLogBaseServiceImpl extends BaseServiceImpl<UserLoginLogDaoImpl, UserLoginLog>
//        implements IUserLoginLogService {
//    /**
//     * 需要注入 DAO,在实例化对象时注入
//     */
//    public UserLoginLogBaseServiceImpl(){
//        setBaseDao(new UserLoginLogDaoImpl());
//    }
//}

import com.cx.mall.user.mapper.IUserInfoMapper;
import com.cx.mall.user.mapper.IUserLoginMapper;
import com.cx.mall.user.mapper.impl.UserInfoMapperImpl;
import com.cx.mall.user.mapper.impl.UserLoginMapperImpl;
import com.cx.mall.user.entity.UserInfo;
import com.cx.mall.user.entity.UserLogin;
import com.cx.mall.user.service.IUserLoginLogService;

import java.net.InetAddress;
import java.time.LocalDateTime;

public class UserLoginLogBaseServiceImpl implements IUserLoginLogService {
    private IUserInfoMapper userInfoDao = new UserInfoMapperImpl();
    private IUserLoginMapper userLoginLogDao = new UserLoginMapperImpl();
    @Override
    public UserInfo login(String username, String password) throws Exception {
        // 按用户名查询
        UserInfo userInfo = userInfoDao.selectOne(username);
        // 比较密码
        if(userInfo != null){
            if(password.equals(userInfo.getPassword())){
                // 写登录日志
                // 获取主机 Ip
                InetAddress inetAddress = InetAddress.getLocalHost();
                String ip = inetAddress.getHostAddress();
                UserLogin log = new UserLogin(
                                        System.currentTimeMillis(),
                                        userInfo.getId(),
                        ip,
                        LocalDateTime.now());
                userLoginLogDao.insert(log);
                return userInfo;
            }else {
                throw new Exception("密码错误");
            }
        }else {
            throw new Exception("用户名错误或用户已禁用");
        }
    }
}