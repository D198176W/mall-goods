//package com.cx.mall.user.controller;
//
//import com.cx.mall.common.util.ResponseVO;
//import com.cx.mall.user.entity.UserInfo;
//import org.mindrot.jbcrypt.BCrypt;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/user")
//public class UserInfoController {
//    @Autowired
//    private IUserService userService;
//    @PostMapping("/register")
//    public ResponseVO register(@RequestBody UserInfo userInfo){
//        // 密码加密
//        String hashpw = BCrypt.hashpw(userInfo.getPassword(),BCrypt.gensalt());
//        userInfo.setPassword(hashpw);
//        // 保存到数据表
//        userService.save(userInfo);
//        return ResponseVO.success();
//    }
//}